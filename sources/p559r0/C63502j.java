package p559r0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p523q0.InterfaceC61731c;
import p523q0.InterfaceC61733e;
import p627u0.C74598a;
import p627u0.C74601d;

/* compiled from: SmallPersistentVector.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010*\n\u0002\b\u000f\b\u0000\u0018\u0000 .*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003:\u0001/B\u0017\u0012\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\n2\u0006\u0010\t\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J)\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\n2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00120\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J%\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\n2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\t\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000b\u0010\u0018J\u001d\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\n2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u00162\u0006\u0010\t\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u00162\u0006\u0010\t\u001a\u00028\u0000H\u0016¢\u0006\u0004\b \u0010\u001fJ\u001d\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00000!2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\"\u0010#J\u0018\u0010$\u001a\u00028\u00002\u0006\u0010\u0017\u001a\u00020\u0016H\u0096\u0002¢\u0006\u0004\b$\u0010%J%\u0010&\u001a\b\u0012\u0004\u0012\u00028\u00000\n2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\t\u001a\u00028\u0000H\u0016¢\u0006\u0004\b&\u0010\u0018J\u001f\u0010(\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0006\u0010'\u001a\u00020\u0016H\u0002¢\u0006\u0004\b(\u0010)R\u001c\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010'\u001a\u00020\u00168VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b,\u0010-¨\u00060"}, m122960d2 = {"Lr0/j;", "E", "Lq0/c;", "Lr0/b;", "", "", "buffer", "<init>", "([Ljava/lang/Object;)V", ModuleResponse.JSON_PROPERTY_ELEMENT, "Lq0/e;", "add", "(Ljava/lang/Object;)Lq0/e;", "", "elements", "addAll", "(Ljava/util/Collection;)Lq0/e;", "Lkotlin/Function1;", "", "predicate", "z", "(Lkotlin/jvm/functions/Function1;)Lq0/e;", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "(ILjava/lang/Object;)Lq0/e;", "c0", "(I)Lq0/e;", "Lq0/e$a;", "builder", "()Lq0/e$a;", "indexOf", "(Ljava/lang/Object;)I", "lastIndexOf", "", "listIterator", "(I)Ljava/util/ListIterator;", "get", "(I)Ljava/lang/Object;", "set", "size", "j", "(I)[Ljava/lang/Object;", "d", "[Ljava/lang/Object;", "getSize", "()I", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: r0.j */
/* loaded from: classes.dex */
public final class C63502j<E> extends AbstractC63494b<E> implements InterfaceC61731c<E> {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: f */
    public static final int f253335f = 8;

    /* renamed from: g */
    @NotNull
    public static final C63502j f253336g = new C63502j(new Object[0]);

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Object[] buffer;

    /* compiled from: SmallPersistentVector.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lr0/j$a;", "", "<init>", "()V", "Lr0/j;", "", "EMPTY", "Lr0/j;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lr0/j;", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: r0.j$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C63502j m197728a() {
            return C63502j.f253336g;
        }

        public Companion() {
        }
    }

    public C63502j(@NotNull Object[] objArr) {
        this.buffer = objArr;
        C74598a.m234687a(objArr.length <= 32);
    }

    @Override // java.util.Collection, java.util.List, p523q0.InterfaceC61733e
    @NotNull
    public InterfaceC61733e<E> add(E element) {
        if (size() >= 32) {
            return new C63497e(this.buffer, C63504l.m197735c(element), size() + 1, 0);
        }
        Object[] objArrCopyOf = Arrays.copyOf(this.buffer, size() + 1);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
        objArrCopyOf[size()] = element;
        return new C63502j(objArrCopyOf);
    }

    @Override // p559r0.AbstractC63494b, java.util.Collection, java.util.List, p523q0.InterfaceC61733e
    @NotNull
    public InterfaceC61733e<E> addAll(@NotNull Collection<? extends E> elements) {
        if (size() + elements.size() > 32) {
            InterfaceC61733e.a<E> aVarBuilder = builder();
            aVarBuilder.addAll(elements);
            return aVarBuilder.build();
        }
        Object[] objArrCopyOf = Arrays.copyOf(this.buffer, size() + elements.size());
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
        int size = size();
        Iterator<? extends E> it = elements.iterator();
        while (it.hasNext()) {
            objArrCopyOf[size] = it.next();
            size++;
        }
        return new C63502j(objArrCopyOf);
    }

    @Override // p523q0.InterfaceC61733e
    @NotNull
    public InterfaceC61733e.a<E> builder() {
        return new C63498f(this, null, this.buffer, 0);
    }

    @Override // p523q0.InterfaceC61733e
    @NotNull
    /* renamed from: c0 */
    public InterfaceC61733e<E> mo192530c0(int index) {
        C74601d.m234691a(index, size());
        if (size() == 1) {
            return f253336g;
        }
        Object[] objArrCopyOf = Arrays.copyOf(this.buffer, size() - 1);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
        ArraysKt___ArraysJvmKt.m123154l(this.buffer, objArrCopyOf, index, index + 1, size());
        return new C63502j(objArrCopyOf);
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public E get(int index) {
        C74601d.m234691a(index, size());
        return (E) this.buffer[index];
    }

    @Override // kotlin.collections.AbstractList, kotlin.collections.AbstractCollection
    public int getSize() {
        return this.buffer.length;
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public int indexOf(Object element) {
        return ArraysKt___ArraysKt.m123265k0(this.buffer, element);
    }

    /* renamed from: j */
    public final Object[] m197727j(int size) {
        return new Object[size];
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public int lastIndexOf(Object element) {
        return ArraysKt___ArraysKt.m123203C0(this.buffer, element);
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    @NotNull
    public ListIterator<E> listIterator(int index) {
        C74601d.m234692b(index, size());
        return new C63495c(this.buffer, index, size());
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    @NotNull
    public InterfaceC61733e<E> set(int index, E element) {
        C74601d.m234691a(index, size());
        Object[] objArr = this.buffer;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, size)");
        objArrCopyOf[index] = element;
        return new C63502j(objArrCopyOf);
    }

    @Override // p523q0.InterfaceC61733e
    @NotNull
    /* renamed from: z */
    public InterfaceC61733e<E> mo192531z(@NotNull Function1<? super E, Boolean> predicate) {
        Object[] objArrCopyOf = this.buffer;
        int size = size();
        int size2 = size();
        boolean z14 = false;
        for (int i14 = 0; i14 < size2; i14++) {
            Object obj = this.buffer[i14];
            if (predicate.invoke(obj).booleanValue()) {
                if (!z14) {
                    Object[] objArr = this.buffer;
                    objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
                    Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, size)");
                    z14 = true;
                    size = i14;
                }
            } else if (z14) {
                objArrCopyOf[size] = obj;
                size++;
            }
        }
        return size == size() ? this : size == 0 ? f253336g : new C63502j(ArraysKt___ArraysJvmKt.m123160r(objArrCopyOf, 0, size));
    }

    @Override // java.util.List, p523q0.InterfaceC61733e
    @NotNull
    public InterfaceC61733e<E> add(int index, E element) {
        C74601d.m234692b(index, size());
        if (index == size()) {
            return add((C63502j<E>) element);
        }
        if (size() < 32) {
            Object[] objArrM197727j = m197727j(size() + 1);
            ArraysKt___ArraysJvmKt.m123158p(this.buffer, objArrM197727j, 0, 0, index, 6, null);
            ArraysKt___ArraysJvmKt.m123154l(this.buffer, objArrM197727j, index + 1, index, size());
            objArrM197727j[index] = element;
            return new C63502j(objArrM197727j);
        }
        Object[] objArr = this.buffer;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, size)");
        ArraysKt___ArraysJvmKt.m123154l(this.buffer, objArrCopyOf, index + 1, index, size() - 1);
        objArrCopyOf[index] = element;
        return new C63497e(objArrCopyOf, C63504l.m197735c(this.buffer[31]), size() + 1, 0);
    }
}
