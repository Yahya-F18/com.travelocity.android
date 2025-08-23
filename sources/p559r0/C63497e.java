package p559r0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import io.ably.lib.transport.Defaults;
import java.util.Arrays;
import java.util.ListIterator;
import kotlin.C53476o1;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;
import p523q0.InterfaceC61733e;
import p627u0.C74598a;
import p627u0.C74601d;

/* compiled from: PersistentVector.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010*\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0018\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003B7\u0012\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004\u0012\u000e\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\r\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ%\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\r\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000e\u0010\u0011J\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0010\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J)\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00150\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c2\u0006\u0010\u0010\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0018\u0010\u001f\u001a\u00028\u00002\u0006\u0010\u0010\u001a\u00020\bH\u0096\u0002¢\u0006\u0004\b\u001f\u0010 J%\u0010!\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\r\u001a\u00028\u0000H\u0016¢\u0006\u0004\b!\u0010\u0011J\u000f\u0010\"\u001a\u00020\bH\u0002¢\u0006\u0004\b\"\u0010#JE\u0010&\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u000e\u0010$\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u000e\u0010%\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004H\u0002¢\u0006\u0004\b&\u0010'JA\u0010)\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0010\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u00042\u0006\u0010(\u001a\u00020\b2\u000e\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004H\u0002¢\u0006\u0004\b)\u0010*J7\u0010,\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0006\u0010+\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b,\u0010-JI\u00100\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0006\u0010(\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\u00052\u0006\u0010/\u001a\u00020.H\u0002¢\u0006\u0004\b0\u00101J=\u00103\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0006\u00102\u001a\u00020\b2\u0006\u0010(\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\bH\u0002¢\u0006\u0004\b3\u00104J5\u00105\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0006\u00102\u001a\u00020\b2\u0006\u0010(\u001a\u00020\bH\u0002¢\u0006\u0004\b5\u00106JA\u00108\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u00042\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0006\u0010(\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\b2\u0006\u00107\u001a\u00020.H\u0002¢\u0006\u0004\b8\u00109J?\u0010:\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0006\u0010(\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\b2\u0006\u00107\u001a\u00020.H\u0002¢\u0006\u0004\b:\u00109J\u001f\u0010;\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0006\u0010\u0010\u001a\u00020\bH\u0002¢\u0006\u0004\b;\u0010<JA\u0010>\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0006\u0010(\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\b2\b\u0010=\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b>\u0010?R\u001c\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u001c\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010AR\u001a\u0010\t\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010#R\u0014\u0010\n\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010C¨\u0006F"}, m122960d2 = {"Lr0/e;", "E", "Lq0/e;", "Lr0/b;", "", "", "root", "tail", "", "size", "rootShift", "<init>", "([Ljava/lang/Object;[Ljava/lang/Object;II)V", ModuleResponse.JSON_PROPERTY_ELEMENT, "add", "(Ljava/lang/Object;)Lq0/e;", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "(ILjava/lang/Object;)Lq0/e;", "c0", "(I)Lq0/e;", "Lkotlin/Function1;", "", "predicate", "z", "(Lkotlin/jvm/functions/Function1;)Lq0/e;", "Lr0/f;", "j", "()Lr0/f;", "", "listIterator", "(I)Ljava/util/ListIterator;", "get", "(I)Ljava/lang/Object;", "set", "w", "()I", "filledTail", "newTail", "s", "([Ljava/lang/Object;[Ljava/lang/Object;[Ljava/lang/Object;)Lr0/e;", "shift", "t", "([Ljava/lang/Object;I[Ljava/lang/Object;)[Ljava/lang/Object;", "tailIndex", "o", "([Ljava/lang/Object;ILjava/lang/Object;)Lr0/e;", "Lr0/d;", "elementCarry", "n", "([Ljava/lang/Object;IILjava/lang/Object;Lr0/d;)[Ljava/lang/Object;", "rootSize", Defaults.ABLY_VERSION_PARAM, "([Ljava/lang/Object;III)Lq0/e;", "q", "([Ljava/lang/Object;II)Lq0/e;", "tailCarry", "p", "([Ljava/lang/Object;IILr0/d;)[Ljava/lang/Object;", "u", "b", "(I)[Ljava/lang/Object;", "e", "y", "([Ljava/lang/Object;IILjava/lang/Object;)[Ljava/lang/Object;", "d", "[Ljava/lang/Object;", PhoneLaunchActivity.TAG, "I", "getSize", "g", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: r0.e */
/* loaded from: classes.dex */
public final class C63497e<E> extends AbstractC63494b<E> implements InterfaceC61733e<E> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Object[] root;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Object[] tail;

    /* renamed from: f, reason: from kotlin metadata */
    public final int size;

    /* renamed from: g, reason: from kotlin metadata */
    public final int rootShift;

    public C63497e(@NotNull Object[] objArr, @NotNull Object[] objArr2, int i14, int i15) {
        this.root = objArr;
        this.tail = objArr2;
        this.size = i14;
        this.rootShift = i15;
        if (!(size() > 32)) {
            C53476o1.m167579a("Trie-based persistent vector should have at least 33 elements, got " + size());
        }
        C74598a.m234687a(size() - C63504l.m197736d(size()) <= C41123b.m123974l(objArr2.length, 32));
    }

    @Override // java.util.Collection, java.util.List, p523q0.InterfaceC61733e
    @NotNull
    public InterfaceC61733e<E> add(E element) {
        int size = size() - m197684w();
        if (size >= 32) {
            return m197680s(this.root, this.tail, C63504l.m197735c(element));
        }
        Object[] objArrCopyOf = Arrays.copyOf(this.tail, 32);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
        objArrCopyOf[size] = element;
        return new C63497e(this.root, objArrCopyOf, size() + 1, this.rootShift);
    }

    /* renamed from: b */
    public final Object[] m197674b(int index) {
        if (m197684w() <= index) {
            return this.tail;
        }
        Object[] objArr = this.root;
        for (int i14 = this.rootShift; i14 > 0; i14 -= 5) {
            Object[] objArr2 = objArr[C63504l.m197733a(index, i14)];
            Intrinsics.m123813h(objArr2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArr = objArr2;
        }
        return objArr;
    }

    @Override // p523q0.InterfaceC61733e
    @NotNull
    /* renamed from: c0 */
    public InterfaceC61733e<E> mo192530c0(int index) {
        C74601d.m234691a(index, size());
        int iM197684w = m197684w();
        return index >= iM197684w ? m197683v(this.root, iM197684w, this.rootShift, index - iM197684w) : m197683v(m197682u(this.root, this.rootShift, index, new C63496d(this.tail[0])), iM197684w, this.rootShift, 0);
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public E get(int index) {
        C74601d.m234691a(index, size());
        return (E) m197674b(index)[index & 31];
    }

    @Override // kotlin.collections.AbstractList, kotlin.collections.AbstractCollection
    public int getSize() {
        return this.size;
    }

    @Override // p523q0.InterfaceC61733e
    @NotNull
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public C63498f<E> builder() {
        return new C63498f<>(this, this.root, this.tail, this.rootShift);
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    @NotNull
    public ListIterator<E> listIterator(int index) {
        C74601d.m234692b(index, size());
        return new C63499g(this.root, this.tail, index, size(), (this.rootShift / 5) + 1);
    }

    /* renamed from: n */
    public final Object[] m197676n(Object[] root, int shift, int index, Object element, C63496d elementCarry) {
        Object[] objArrCopyOf;
        int iM197733a = C63504l.m197733a(index, shift);
        if (shift == 0) {
            if (iM197733a == 0) {
                objArrCopyOf = new Object[32];
            } else {
                objArrCopyOf = Arrays.copyOf(root, 32);
                Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
            }
            ArraysKt___ArraysJvmKt.m123154l(root, objArrCopyOf, iM197733a + 1, iM197733a, 31);
            elementCarry.m197673b(root[31]);
            objArrCopyOf[iM197733a] = element;
            return objArrCopyOf;
        }
        Object[] objArrCopyOf2 = Arrays.copyOf(root, 32);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf2, "copyOf(this, newSize)");
        int i14 = shift - 5;
        Object obj = root[iM197733a];
        Intrinsics.m123813h(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrCopyOf2[iM197733a] = m197676n((Object[]) obj, i14, index, element, elementCarry);
        while (true) {
            iM197733a++;
            if (iM197733a >= 32 || objArrCopyOf2[iM197733a] == null) {
                break;
            }
            Object obj2 = root[iM197733a];
            Intrinsics.m123813h(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrCopyOf2[iM197733a] = m197676n((Object[]) obj2, i14, 0, elementCarry.getValue(), elementCarry);
        }
        return objArrCopyOf2;
    }

    /* renamed from: o */
    public final C63497e<E> m197677o(Object[] root, int tailIndex, Object element) {
        int size = size() - m197684w();
        Object[] objArrCopyOf = Arrays.copyOf(this.tail, 32);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
        if (size < 32) {
            ArraysKt___ArraysJvmKt.m123154l(this.tail, objArrCopyOf, tailIndex + 1, tailIndex, size);
            objArrCopyOf[tailIndex] = element;
            return new C63497e<>(root, objArrCopyOf, size() + 1, this.rootShift);
        }
        Object[] objArr = this.tail;
        Object obj = objArr[31];
        ArraysKt___ArraysJvmKt.m123154l(objArr, objArrCopyOf, tailIndex + 1, tailIndex, size - 1);
        objArrCopyOf[tailIndex] = element;
        return m197680s(root, objArrCopyOf, C63504l.m197735c(obj));
    }

    /* renamed from: p */
    public final Object[] m197678p(Object[] root, int shift, int index, C63496d tailCarry) {
        Object[] objArrM197678p;
        int iM197733a = C63504l.m197733a(index, shift);
        if (shift == 5) {
            tailCarry.m197673b(root[iM197733a]);
            objArrM197678p = null;
        } else {
            Object obj = root[iM197733a];
            Intrinsics.m123813h(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrM197678p = m197678p((Object[]) obj, shift - 5, index, tailCarry);
        }
        if (objArrM197678p == null && iM197733a == 0) {
            return null;
        }
        Object[] objArrCopyOf = Arrays.copyOf(root, 32);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
        objArrCopyOf[iM197733a] = objArrM197678p;
        return objArrCopyOf;
    }

    /* renamed from: q */
    public final InterfaceC61733e<E> m197679q(Object[] root, int rootSize, int shift) {
        if (shift == 0) {
            if (root.length == 33) {
                root = Arrays.copyOf(root, 32);
                Intrinsics.checkNotNullExpressionValue(root, "copyOf(this, newSize)");
            }
            return new C63502j(root);
        }
        C63496d c63496d = new C63496d(null);
        Object[] objArrM197678p = m197678p(root, shift, rootSize - 1, c63496d);
        Intrinsics.m123812g(objArrM197678p);
        Object value = c63496d.getValue();
        Intrinsics.m123813h(value, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object[] objArr = (Object[]) value;
        if (objArrM197678p[1] != null) {
            return new C63497e(objArrM197678p, objArr, rootSize, shift);
        }
        Object obj = objArrM197678p[0];
        Intrinsics.m123813h(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        return new C63497e((Object[]) obj, objArr, rootSize, shift - 5);
    }

    /* renamed from: s */
    public final C63497e<E> m197680s(Object[] root, Object[] filledTail, Object[] newTail) {
        int size = size() >> 5;
        int i14 = this.rootShift;
        if (size <= (1 << i14)) {
            return new C63497e<>(m197681t(root, i14, filledTail), newTail, size() + 1, this.rootShift);
        }
        Object[] objArrM197735c = C63504l.m197735c(root);
        int i15 = this.rootShift + 5;
        return new C63497e<>(m197681t(objArrM197735c, i15, filledTail), newTail, size() + 1, i15);
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    @NotNull
    public InterfaceC61733e<E> set(int index, E element) {
        C74601d.m234691a(index, size());
        if (m197684w() > index) {
            return new C63497e(m197685y(this.root, this.rootShift, index, element), this.tail, size(), this.rootShift);
        }
        Object[] objArrCopyOf = Arrays.copyOf(this.tail, 32);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
        objArrCopyOf[index & 31] = element;
        return new C63497e(this.root, objArrCopyOf, size(), this.rootShift);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0019  */
    /* renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object[] m197681t(java.lang.Object[] r4, int r5, java.lang.Object[] r6) {
        /*
            r3 = this;
            int r0 = r3.size()
            int r0 = r0 + (-1)
            int r0 = p559r0.C63504l.m197733a(r0, r5)
            r1 = 32
            if (r4 == 0) goto L19
            java.lang.Object[] r4 = java.util.Arrays.copyOf(r4, r1)
            java.lang.String r2 = "copyOf(this, newSize)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r2)
            if (r4 != 0) goto L1b
        L19:
            java.lang.Object[] r4 = new java.lang.Object[r1]
        L1b:
            r1 = 5
            if (r5 != r1) goto L21
            r4[r0] = r6
            return r4
        L21:
            r2 = r4[r0]
            java.lang.Object[] r2 = (java.lang.Object[]) r2
            int r5 = r5 - r1
            java.lang.Object[] r3 = r3.m197681t(r2, r5, r6)
            r4[r0] = r3
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: p559r0.C63497e.m197681t(java.lang.Object[], int, java.lang.Object[]):java.lang.Object[]");
    }

    /* renamed from: u */
    public final Object[] m197682u(Object[] root, int shift, int index, C63496d tailCarry) {
        Object[] objArrCopyOf;
        int iM197733a = C63504l.m197733a(index, shift);
        if (shift == 0) {
            if (iM197733a == 0) {
                objArrCopyOf = new Object[32];
            } else {
                objArrCopyOf = Arrays.copyOf(root, 32);
                Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
            }
            ArraysKt___ArraysJvmKt.m123154l(root, objArrCopyOf, iM197733a, iM197733a + 1, 32);
            objArrCopyOf[31] = tailCarry.getValue();
            tailCarry.m197673b(root[iM197733a]);
            return objArrCopyOf;
        }
        int iM197733a2 = root[31] == null ? C63504l.m197733a(m197684w() - 1, shift) : 31;
        Object[] objArrCopyOf2 = Arrays.copyOf(root, 32);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf2, "copyOf(this, newSize)");
        int i14 = shift - 5;
        int i15 = iM197733a + 1;
        if (i15 <= iM197733a2) {
            while (true) {
                Object obj = objArrCopyOf2[iM197733a2];
                Intrinsics.m123813h(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                objArrCopyOf2[iM197733a2] = m197682u((Object[]) obj, i14, 0, tailCarry);
                if (iM197733a2 == i15) {
                    break;
                }
                iM197733a2--;
            }
        }
        Object obj2 = objArrCopyOf2[iM197733a];
        Intrinsics.m123813h(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrCopyOf2[iM197733a] = m197682u((Object[]) obj2, i14, index, tailCarry);
        return objArrCopyOf2;
    }

    /* renamed from: v */
    public final InterfaceC61733e<E> m197683v(Object[] root, int rootSize, int shift, int index) {
        int size = size() - rootSize;
        C74598a.m234687a(index < size);
        if (size == 1) {
            return m197679q(root, rootSize, shift);
        }
        Object[] objArrCopyOf = Arrays.copyOf(this.tail, 32);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
        int i14 = size - 1;
        if (index < i14) {
            ArraysKt___ArraysJvmKt.m123154l(this.tail, objArrCopyOf, index, index + 1, size);
        }
        objArrCopyOf[i14] = null;
        return new C63497e(root, objArrCopyOf, (rootSize + size) - 1, shift);
    }

    /* renamed from: w */
    public final int m197684w() {
        return C63504l.m197736d(size());
    }

    /* renamed from: y */
    public final Object[] m197685y(Object[] root, int shift, int index, Object e14) {
        int iM197733a = C63504l.m197733a(index, shift);
        Object[] objArrCopyOf = Arrays.copyOf(root, 32);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
        if (shift == 0) {
            objArrCopyOf[iM197733a] = e14;
            return objArrCopyOf;
        }
        Object obj = objArrCopyOf[iM197733a];
        Intrinsics.m123813h(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrCopyOf[iM197733a] = m197685y((Object[]) obj, shift - 5, index, e14);
        return objArrCopyOf;
    }

    @Override // p523q0.InterfaceC61733e
    @NotNull
    /* renamed from: z */
    public InterfaceC61733e<E> mo192531z(@NotNull Function1<? super E, Boolean> predicate) {
        C63498f<E> c63498fBuilder = builder();
        c63498fBuilder.m197706S(predicate);
        return c63498fBuilder.build();
    }

    @Override // java.util.List, p523q0.InterfaceC61733e
    @NotNull
    public InterfaceC61733e<E> add(int index, E element) {
        C74601d.m234692b(index, size());
        if (index == size()) {
            return add((C63497e<E>) element);
        }
        int iM197684w = m197684w();
        if (index >= iM197684w) {
            return m197677o(this.root, index - iM197684w, element);
        }
        C63496d c63496d = new C63496d(null);
        return m197677o(m197676n(this.root, this.rootShift, index, element, c63496d), 0, c63496d.getValue());
    }
}
