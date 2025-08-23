package p606t0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.AbstractSet;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p523q0.InterfaceC61735g;
import p591s0.C66928d;
import p627u0.C74600c;

/* compiled from: PersistentOrderedSet.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010(\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0006\b\u0000\u0018\u0000 $*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003:\u0001%B/\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010\f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010\f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0012\u0010\u0011J\u0016\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0013H\u0096\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u001b\u0010\u0019R&\u0010\t\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\b0\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010#\u001a\u00020 8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"¨\u0006&"}, m122960d2 = {"Lt0/b;", "E", "Lkotlin/collections/AbstractSet;", "Lq0/g;", "", "firstElement", "lastElement", "Ls0/d;", "Lt0/a;", "hashMap", "<init>", "(Ljava/lang/Object;Ljava/lang/Object;Ls0/d;)V", ModuleResponse.JSON_PROPERTY_ELEMENT, "", "contains", "(Ljava/lang/Object;)Z", "add", "(Ljava/lang/Object;)Lq0/g;", "remove", "", "iterator", "()Ljava/util/Iterator;", "e", "Ljava/lang/Object;", "getFirstElement$runtime_release", "()Ljava/lang/Object;", PhoneLaunchActivity.TAG, "getLastElement$runtime_release", "g", "Ls0/d;", "getHashMap$runtime_release", "()Ls0/d;", "", "getSize", "()I", "size", "h", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: t0.b */
/* loaded from: classes.dex */
public final class C71251b<E> extends AbstractSet<E> implements InterfaceC61735g<E> {

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: i */
    public static final int f285462i = 8;

    /* renamed from: j */
    @NotNull
    public static final C71251b f285463j;

    /* renamed from: e, reason: from kotlin metadata */
    public final Object firstElement;

    /* renamed from: f, reason: from kotlin metadata */
    public final Object lastElement;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final C66928d<E, C71250a> hashMap;

    /* compiled from: PersistentOrderedSet.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005\"\u0004\b\u0001\u0010\u0004H\u0000¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lt0/b$a;", "", "<init>", "()V", "E", "Lq0/g;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lq0/g;", "Lt0/b;", "", "EMPTY", "Lt0/b;", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: t0.b$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final <E> InterfaceC61735g<E> m222909a() {
            return C71251b.f285463j;
        }

        public Companion() {
        }
    }

    static {
        C74600c c74600c = C74600c.f301651a;
        f285463j = new C71251b(c74600c, c74600c, C66928d.INSTANCE.m209779a());
    }

    public C71251b(Object obj, Object obj2, @NotNull C66928d<E, C71250a> c66928d) {
        this.firstElement = obj;
        this.lastElement = obj2;
        this.hashMap = c66928d;
    }

    @Override // java.util.Collection, java.util.Set, p523q0.InterfaceC61735g
    @NotNull
    public InterfaceC61735g<E> add(E element) {
        if (this.hashMap.containsKey(element)) {
            return this;
        }
        if (isEmpty()) {
            return new C71251b(element, element, this.hashMap.m209777u(element, new C71250a()));
        }
        Object obj = this.lastElement;
        Object obj2 = this.hashMap.get(obj);
        Intrinsics.m123812g(obj2);
        return new C71251b(this.firstElement, element, this.hashMap.m209777u(obj, ((C71250a) obj2).m222906e(element)).m209777u(element, new C71250a(obj)));
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object element) {
        return this.hashMap.containsKey(element);
    }

    @Override // kotlin.collections.AbstractCollection
    /* renamed from: getSize */
    public int get_size() {
        return this.hashMap.size();
    }

    @Override // kotlin.collections.AbstractSet, kotlin.collections.AbstractCollection, java.util.Collection, java.lang.Iterable
    @NotNull
    public Iterator<E> iterator() {
        return new C71252c(this.firstElement, this.hashMap);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Collection, java.util.Set, p523q0.InterfaceC61735g
    @NotNull
    public InterfaceC61735g<E> remove(E element) {
        C71250a c71250a = this.hashMap.get(element);
        if (c71250a == null) {
            return this;
        }
        C66928d c66928dM209778v = this.hashMap.m209778v(element);
        if (c71250a.m222903b()) {
            V v14 = c66928dM209778v.get(c71250a.getPrevious());
            Intrinsics.m123812g(v14);
            c66928dM209778v = c66928dM209778v.m209777u(c71250a.getPrevious(), ((C71250a) v14).m222906e(c71250a.getNext()));
        }
        if (c71250a.m222902a()) {
            V v15 = c66928dM209778v.get(c71250a.getNext());
            Intrinsics.m123812g(v15);
            c66928dM209778v = c66928dM209778v.m209777u(c71250a.getNext(), ((C71250a) v15).m222907f(c71250a.getPrevious()));
        }
        return new C71251b(!c71250a.m222903b() ? c71250a.getNext() : this.firstElement, !c71250a.m222902a() ? c71250a.getPrevious() : this.lastElement, c66928dM209778v);
    }
}
