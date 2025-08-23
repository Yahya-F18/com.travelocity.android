package p760y0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import kotlin.C53476o1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CollectionToArray;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMutableList;
import org.jetbrains.annotations.NotNull;
import p523q0.C61729a;
import p523q0.InterfaceC61733e;

/* compiled from: SnapshotStateList.kt */
@Metadata(m122959d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010)\n\u0002\b\u0003\n\u0002\u0010+\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u00022\b\u0012\u0004\u0012\u00028\u00000\u00032\u00060\u0004j\u0002`\u0005:\u0001TB\u0007¢\u0006\u0004\b\u0006\u0010\u0007J)\u0010\u000b\u001a\u00020\t2\u0018\u0010\n\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0013\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u0018\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u001a\u001a\u00020\t2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0018\u0010\u001e\u001a\u00028\u00002\u0006\u0010\u001d\u001a\u00020\u001cH\u0096\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u001c2\u0006\u0010\u0015\u001a\u00028\u0000H\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\tH\u0016¢\u0006\u0004\b\"\u0010#J\u0016\u0010%\u001a\b\u0012\u0004\u0012\u00028\u00000$H\u0096\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u00020\u001c2\u0006\u0010\u0015\u001a\u00028\u0000H\u0016¢\u0006\u0004\b'\u0010!J\u0015\u0010)\u001a\b\u0012\u0004\u0012\u00028\u00000(H\u0016¢\u0006\u0004\b)\u0010*J\u001d\u0010)\u001a\b\u0012\u0004\u0012\u00028\u00000(2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b)\u0010+J%\u0010.\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010,\u001a\u00020\u001c2\u0006\u0010-\u001a\u00020\u001cH\u0016¢\u0006\u0004\b.\u0010/J\u000f\u00101\u001a\u000200H\u0016¢\u0006\u0004\b1\u00102J\u0017\u00103\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00028\u0000H\u0016¢\u0006\u0004\b3\u0010\u0017J\u001f\u00103\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0015\u001a\u00028\u0000H\u0016¢\u0006\u0004\b3\u00104J%\u00105\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\u001c2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u0018H\u0016¢\u0006\u0004\b5\u00106J\u001d\u00105\u001a\u00020\t2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u0018H\u0016¢\u0006\u0004\b5\u0010\u001bJ\u000f\u00107\u001a\u00020\u000fH\u0016¢\u0006\u0004\b7\u0010\u0007J\u0017\u00108\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00028\u0000H\u0016¢\u0006\u0004\b8\u0010\u0017J\u001d\u00109\u001a\u00020\t2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u0018H\u0016¢\u0006\u0004\b9\u0010\u001bJ\u0017\u0010:\u001a\u00028\u00002\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b:\u0010\u001fJ\u001d\u0010;\u001a\u00020\t2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u0018H\u0016¢\u0006\u0004\b;\u0010\u001bJ \u0010<\u001a\u00028\u00002\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0015\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b<\u0010=J\u001d\u0010>\u001a\u00020\u000f2\u0006\u0010,\u001a\u00020\u001c2\u0006\u0010-\u001a\u00020\u001c¢\u0006\u0004\b>\u0010?J-\u0010B\u001a\u00020\u001c2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u00182\u0006\u0010@\u001a\u00020\u001c2\u0006\u0010A\u001a\u00020\u001cH\u0000¢\u0006\u0004\bB\u0010CR$\u0010I\u001a\u00020\r2\u0006\u0010D\u001a\u00020\r8\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010HR\u0014\u0010L\u001a\u00020\u001c8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bJ\u0010KR \u0010Q\u001a\b\u0012\u0004\u0012\u00028\u00000M8@X\u0080\u0004¢\u0006\f\u0012\u0004\bP\u0010\u0007\u001a\u0004\bN\u0010OR\u0014\u0010S\u001a\u00020\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bR\u0010K¨\u0006U"}, m122960d2 = {"Ly0/v;", "T", "Ly0/g0;", "", "Ljava/util/RandomAccess;", "Lkotlin/collections/RandomAccess;", "<init>", "()V", "Lkotlin/Function1;", "", "block", "n", "(Lkotlin/jvm/functions/Function1;)Z", "Ly0/i0;", "value", "", "prependStateRecord", "(Ly0/i0;)V", "", "s", "()Ljava/util/List;", ModuleResponse.JSON_PROPERTY_ELEMENT, "contains", "(Ljava/lang/Object;)Z", "", "elements", "containsAll", "(Ljava/util/Collection;)Z", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "get", "(I)Ljava/lang/Object;", "indexOf", "(Ljava/lang/Object;)I", "isEmpty", "()Z", "", "iterator", "()Ljava/util/Iterator;", "lastIndexOf", "", "listIterator", "()Ljava/util/ListIterator;", "(I)Ljava/util/ListIterator;", "fromIndex", "toIndex", "subList", "(II)Ljava/util/List;", "", "toString", "()Ljava/lang/String;", "add", "(ILjava/lang/Object;)V", "addAll", "(ILjava/util/Collection;)Z", "clear", "remove", "removeAll", "o", "retainAll", "set", "(ILjava/lang/Object;)Ljava/lang/Object;", "p", "(II)V", "start", "end", "q", "(Ljava/util/Collection;II)I", "<set-?>", "d", "Ly0/i0;", "getFirstStateRecord", "()Ly0/i0;", "firstStateRecord", "k", "()I", "structure", "Ly0/v$a;", "b", "()Ly0/v$a;", "getReadable$runtime_release$annotations", "readable", "j", "size", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: y0.v, reason: from toString */
/* loaded from: classes.dex */
public final class SnapshotStateList<T> implements InterfaceC84447g0, List<T>, RandomAccess, KMutableList {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public AbstractC84451i0 firstStateRecord;

    /* compiled from: SnapshotStateList.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u000b\b\u0000\u0018\u0000*\u0004\b\u0001\u0010\u00012\u00020\u0002B\u0017\b\u0000\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fR(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u00038\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\t\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0006R\"\u0010\u0017\u001a\u00020\u00118\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\"\u0010\u001b\u001a\u00020\u00118\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0012\u001a\u0004\b\u0019\u0010\u0014\"\u0004\b\u001a\u0010\u0016¨\u0006\u001c"}, m122960d2 = {"Ly0/v$a;", "T", "Ly0/i0;", "Lq0/e;", "list", "<init>", "(Lq0/e;)V", "value", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ly0/i0;)V", "d", "()Ly0/i0;", "Lq0/e;", "i", "()Lq0/e;", "l", "", "I", "j", "()I", "m", "(I)V", "modification", "e", "k", "n", "structuralChange", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: y0.v$a */
    public static final class a<T> extends AbstractC84451i0 {

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public InterfaceC61733e<? extends T> list;

        /* renamed from: d, reason: from kotlin metadata */
        public int modification;

        /* renamed from: e, reason: from kotlin metadata */
        public int structuralChange;

        public a(@NotNull InterfaceC61733e<? extends T> interfaceC61733e) {
            this.list = interfaceC61733e;
        }

        @Override // p760y0.AbstractC84451i0
        /* renamed from: c */
        public void mo9482c(@NotNull AbstractC84451i0 value) {
            synchronized (C84468w.f348086a) {
                Intrinsics.m123813h(value, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord.assign$lambda$0>");
                this.list = ((a) value).list;
                this.modification = ((a) value).modification;
                this.structuralChange = ((a) value).structuralChange;
                Unit unit = Unit.f159932a;
            }
        }

        @Override // p760y0.AbstractC84451i0
        @NotNull
        /* renamed from: d */
        public AbstractC84451i0 mo9483d() {
            return new a(this.list);
        }

        @NotNull
        /* renamed from: i */
        public final InterfaceC61733e<T> m265898i() {
            return this.list;
        }

        /* renamed from: j, reason: from getter */
        public final int getModification() {
            return this.modification;
        }

        /* renamed from: k, reason: from getter */
        public final int getStructuralChange() {
            return this.structuralChange;
        }

        /* renamed from: l */
        public final void m265901l(@NotNull InterfaceC61733e<? extends T> interfaceC61733e) {
            this.list = interfaceC61733e;
        }

        /* renamed from: m */
        public final void m265902m(int i14) {
            this.modification = i14;
        }

        /* renamed from: n */
        public final void m265903n(int i14) {
            this.structuralChange = i14;
        }
    }

    /* compiled from: SnapshotStateList.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;)Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: y0.v$b */
    public static final class b extends Lambda implements Function1<List<T>, Boolean> {

        /* renamed from: d */
        public final /* synthetic */ int f348083d;

        /* renamed from: e */
        public final /* synthetic */ Collection<T> f348084e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(int i14, Collection<? extends T> collection) {
            super(1);
            this.f348083d = i14;
            this.f348084e = collection;
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(@NotNull List<T> list) {
            return Boolean.valueOf(list.addAll(this.f348083d, this.f348084e));
        }
    }

    /* compiled from: SnapshotStateList.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;)Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: y0.v$c */
    public static final class c extends Lambda implements Function1<List<T>, Boolean> {

        /* renamed from: d */
        public final /* synthetic */ Collection<T> f348085d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(Collection<? extends T> collection) {
            super(1);
            this.f348085d = collection;
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(@NotNull List<T> list) {
            return Boolean.valueOf(list.retainAll(this.f348085d));
        }
    }

    public SnapshotStateList() {
        InterfaceC61733e interfaceC61733eM192528b = C61729a.m192528b();
        a aVar = new a(interfaceC61733eM192528b);
        if (AbstractC84454k.INSTANCE.m265769e()) {
            a aVar2 = new a(interfaceC61733eM192528b);
            aVar2.m265743h(1);
            aVar.m265742g(aVar2);
        }
        this.firstStateRecord = aVar;
    }

    @Override // java.util.List, java.util.Collection
    public boolean add(T element) {
        int modification;
        InterfaceC61733e<T> interfaceC61733eM265898i;
        boolean z14;
        AbstractC84454k abstractC84454kM265767c;
        do {
            synchronized (C84468w.f348086a) {
                AbstractC84451i0 firstStateRecord = getFirstStateRecord();
                Intrinsics.m123813h(firstStateRecord, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                a aVar = (a) C84461p.m265818F((a) firstStateRecord);
                modification = aVar.getModification();
                interfaceC61733eM265898i = aVar.m265898i();
                Unit unit = Unit.f159932a;
            }
            Intrinsics.m123812g(interfaceC61733eM265898i);
            InterfaceC61733e<T> interfaceC61733eAdd = interfaceC61733eM265898i.add((InterfaceC61733e<T>) element);
            z14 = false;
            if (Intrinsics.m123810e(interfaceC61733eAdd, interfaceC61733eM265898i)) {
                return false;
            }
            AbstractC84451i0 firstStateRecord2 = getFirstStateRecord();
            Intrinsics.m123813h(firstStateRecord2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            a aVar2 = (a) firstStateRecord2;
            C84461p.m265822J();
            synchronized (C84461p.m265821I()) {
                abstractC84454kM265767c = AbstractC84454k.INSTANCE.m265767c();
                a aVar3 = (a) C84461p.m265854h0(aVar2, this, abstractC84454kM265767c);
                synchronized (C84468w.f348086a) {
                    if (aVar3.getModification() == modification) {
                        aVar3.m265901l(interfaceC61733eAdd);
                        aVar3.m265903n(aVar3.getStructuralChange() + 1);
                        aVar3.m265902m(aVar3.getModification() + 1);
                        z14 = true;
                    }
                }
            }
            C84461p.m265829Q(abstractC84454kM265767c, this);
        } while (!z14);
        return true;
    }

    @Override // java.util.List
    public boolean addAll(int index, @NotNull Collection<? extends T> elements) {
        return m265893n(new b(index, elements));
    }

    @NotNull
    /* renamed from: b */
    public final a<T> m265890b() {
        AbstractC84451i0 firstStateRecord = getFirstStateRecord();
        Intrinsics.m123813h(firstStateRecord, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        return (a) C84461p.m265836X((a) firstStateRecord, this);
    }

    @Override // java.util.List, java.util.Collection
    public void clear() {
        AbstractC84454k abstractC84454kM265767c;
        AbstractC84451i0 firstStateRecord = getFirstStateRecord();
        Intrinsics.m123813h(firstStateRecord, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        a aVar = (a) firstStateRecord;
        C84461p.m265822J();
        synchronized (C84461p.m265821I()) {
            abstractC84454kM265767c = AbstractC84454k.INSTANCE.m265767c();
            a aVar2 = (a) C84461p.m265854h0(aVar, this, abstractC84454kM265767c);
            synchronized (C84468w.f348086a) {
                aVar2.m265901l(C61729a.m192528b());
                aVar2.m265902m(aVar2.getModification() + 1);
                aVar2.m265903n(aVar2.getStructuralChange() + 1);
            }
        }
        C84461p.m265829Q(abstractC84454kM265767c, this);
    }

    @Override // java.util.List, java.util.Collection
    public boolean contains(Object element) {
        return m265890b().m265898i().contains(element);
    }

    @Override // java.util.List, java.util.Collection
    public boolean containsAll(@NotNull Collection<? extends Object> elements) {
        return m265890b().m265898i().containsAll(elements);
    }

    @Override // java.util.List
    public T get(int index) {
        return m265890b().m265898i().get(index);
    }

    @Override // p760y0.InterfaceC84447g0
    @NotNull
    public AbstractC84451i0 getFirstStateRecord() {
        return this.firstStateRecord;
    }

    @Override // java.util.List
    public int indexOf(Object element) {
        return m265890b().m265898i().indexOf(element);
    }

    @Override // java.util.List, java.util.Collection
    public boolean isEmpty() {
        return m265890b().m265898i().isEmpty();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    @NotNull
    public Iterator<T> iterator() {
        return listIterator();
    }

    /* renamed from: j */
    public int m265891j() {
        return m265890b().m265898i().size();
    }

    /* renamed from: k */
    public final int m265892k() {
        AbstractC84451i0 firstStateRecord = getFirstStateRecord();
        Intrinsics.m123813h(firstStateRecord, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        return ((a) C84461p.m265818F((a) firstStateRecord)).getStructuralChange();
    }

    @Override // java.util.List
    public int lastIndexOf(Object element) {
        return m265890b().m265898i().lastIndexOf(element);
    }

    @Override // java.util.List
    @NotNull
    public ListIterator<T> listIterator() {
        return new C84437b0(this, 0);
    }

    /* renamed from: n */
    public final boolean m265893n(Function1<? super List<T>, Boolean> block) {
        int modification;
        InterfaceC61733e<T> interfaceC61733eM265898i;
        Boolean boolInvoke;
        AbstractC84454k abstractC84454kM265767c;
        boolean z14;
        do {
            synchronized (C84468w.f348086a) {
                AbstractC84451i0 firstStateRecord = getFirstStateRecord();
                Intrinsics.m123813h(firstStateRecord, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                a aVar = (a) C84461p.m265818F((a) firstStateRecord);
                modification = aVar.getModification();
                interfaceC61733eM265898i = aVar.m265898i();
                Unit unit = Unit.f159932a;
            }
            Intrinsics.m123812g(interfaceC61733eM265898i);
            InterfaceC61733e.a<T> aVarBuilder = interfaceC61733eM265898i.builder();
            boolInvoke = block.invoke(aVarBuilder);
            InterfaceC61733e<T> interfaceC61733eBuild = aVarBuilder.build();
            if (Intrinsics.m123810e(interfaceC61733eBuild, interfaceC61733eM265898i)) {
                break;
            }
            AbstractC84451i0 firstStateRecord2 = getFirstStateRecord();
            Intrinsics.m123813h(firstStateRecord2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            a aVar2 = (a) firstStateRecord2;
            C84461p.m265822J();
            synchronized (C84461p.m265821I()) {
                abstractC84454kM265767c = AbstractC84454k.INSTANCE.m265767c();
                a aVar3 = (a) C84461p.m265854h0(aVar2, this, abstractC84454kM265767c);
                synchronized (C84468w.f348086a) {
                    if (aVar3.getModification() == modification) {
                        aVar3.m265901l(interfaceC61733eBuild);
                        z14 = true;
                        aVar3.m265902m(aVar3.getModification() + 1);
                        aVar3.m265903n(aVar3.getStructuralChange() + 1);
                    } else {
                        z14 = false;
                    }
                }
            }
            C84461p.m265829Q(abstractC84454kM265767c, this);
        } while (!z14);
        return boolInvoke.booleanValue();
    }

    /* renamed from: o */
    public T m265894o(int index) {
        int modification;
        InterfaceC61733e<T> interfaceC61733eM265898i;
        AbstractC84454k abstractC84454kM265767c;
        boolean z14;
        T t14 = get(index);
        do {
            synchronized (C84468w.f348086a) {
                AbstractC84451i0 firstStateRecord = getFirstStateRecord();
                Intrinsics.m123813h(firstStateRecord, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                a aVar = (a) C84461p.m265818F((a) firstStateRecord);
                modification = aVar.getModification();
                interfaceC61733eM265898i = aVar.m265898i();
                Unit unit = Unit.f159932a;
            }
            Intrinsics.m123812g(interfaceC61733eM265898i);
            InterfaceC61733e<T> interfaceC61733eMo192530c0 = interfaceC61733eM265898i.mo192530c0(index);
            if (Intrinsics.m123810e(interfaceC61733eMo192530c0, interfaceC61733eM265898i)) {
                return t14;
            }
            AbstractC84451i0 firstStateRecord2 = getFirstStateRecord();
            Intrinsics.m123813h(firstStateRecord2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            a aVar2 = (a) firstStateRecord2;
            C84461p.m265822J();
            synchronized (C84461p.m265821I()) {
                abstractC84454kM265767c = AbstractC84454k.INSTANCE.m265767c();
                a aVar3 = (a) C84461p.m265854h0(aVar2, this, abstractC84454kM265767c);
                synchronized (C84468w.f348086a) {
                    if (aVar3.getModification() == modification) {
                        aVar3.m265901l(interfaceC61733eMo192530c0);
                        z14 = true;
                        aVar3.m265903n(aVar3.getStructuralChange() + 1);
                        aVar3.m265902m(aVar3.getModification() + 1);
                    } else {
                        z14 = false;
                    }
                }
            }
            C84461p.m265829Q(abstractC84454kM265767c, this);
        } while (!z14);
        return t14;
    }

    /* renamed from: p */
    public final void m265895p(int fromIndex, int toIndex) {
        int modification;
        InterfaceC61733e<T> interfaceC61733eM265898i;
        AbstractC84454k abstractC84454kM265767c;
        boolean z14;
        do {
            synchronized (C84468w.f348086a) {
                AbstractC84451i0 firstStateRecord = getFirstStateRecord();
                Intrinsics.m123813h(firstStateRecord, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                a aVar = (a) C84461p.m265818F((a) firstStateRecord);
                modification = aVar.getModification();
                interfaceC61733eM265898i = aVar.m265898i();
                Unit unit = Unit.f159932a;
            }
            Intrinsics.m123812g(interfaceC61733eM265898i);
            InterfaceC61733e.a<T> aVarBuilder = interfaceC61733eM265898i.builder();
            aVarBuilder.subList(fromIndex, toIndex).clear();
            InterfaceC61733e<T> interfaceC61733eBuild = aVarBuilder.build();
            if (Intrinsics.m123810e(interfaceC61733eBuild, interfaceC61733eM265898i)) {
                return;
            }
            AbstractC84451i0 firstStateRecord2 = getFirstStateRecord();
            Intrinsics.m123813h(firstStateRecord2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            a aVar2 = (a) firstStateRecord2;
            C84461p.m265822J();
            synchronized (C84461p.m265821I()) {
                abstractC84454kM265767c = AbstractC84454k.INSTANCE.m265767c();
                a aVar3 = (a) C84461p.m265854h0(aVar2, this, abstractC84454kM265767c);
                synchronized (C84468w.f348086a) {
                    if (aVar3.getModification() == modification) {
                        aVar3.m265901l(interfaceC61733eBuild);
                        z14 = true;
                        aVar3.m265902m(aVar3.getModification() + 1);
                        aVar3.m265903n(aVar3.getStructuralChange() + 1);
                    } else {
                        z14 = false;
                    }
                }
            }
            C84461p.m265829Q(abstractC84454kM265767c, this);
        } while (!z14);
    }

    @Override // p760y0.InterfaceC84447g0
    public void prependStateRecord(@NotNull AbstractC84451i0 value) {
        value.m265742g(getFirstStateRecord());
        Intrinsics.m123813h(value, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        this.firstStateRecord = (a) value;
    }

    /* renamed from: q */
    public final int m265896q(@NotNull Collection<? extends T> elements, int start, int end) {
        int modification;
        InterfaceC61733e<T> interfaceC61733eM265898i;
        AbstractC84454k abstractC84454kM265767c;
        boolean z14;
        int size = size();
        do {
            synchronized (C84468w.f348086a) {
                AbstractC84451i0 firstStateRecord = getFirstStateRecord();
                Intrinsics.m123813h(firstStateRecord, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                a aVar = (a) C84461p.m265818F((a) firstStateRecord);
                modification = aVar.getModification();
                interfaceC61733eM265898i = aVar.m265898i();
                Unit unit = Unit.f159932a;
            }
            Intrinsics.m123812g(interfaceC61733eM265898i);
            InterfaceC61733e.a<T> aVarBuilder = interfaceC61733eM265898i.builder();
            aVarBuilder.subList(start, end).retainAll(elements);
            InterfaceC61733e<T> interfaceC61733eBuild = aVarBuilder.build();
            if (Intrinsics.m123810e(interfaceC61733eBuild, interfaceC61733eM265898i)) {
                break;
            }
            AbstractC84451i0 firstStateRecord2 = getFirstStateRecord();
            Intrinsics.m123813h(firstStateRecord2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            a aVar2 = (a) firstStateRecord2;
            C84461p.m265822J();
            synchronized (C84461p.m265821I()) {
                abstractC84454kM265767c = AbstractC84454k.INSTANCE.m265767c();
                a aVar3 = (a) C84461p.m265854h0(aVar2, this, abstractC84454kM265767c);
                synchronized (C84468w.f348086a) {
                    if (aVar3.getModification() == modification) {
                        aVar3.m265901l(interfaceC61733eBuild);
                        z14 = true;
                        aVar3.m265902m(aVar3.getModification() + 1);
                        aVar3.m265903n(aVar3.getStructuralChange() + 1);
                    } else {
                        z14 = false;
                    }
                }
            }
            C84461p.m265829Q(abstractC84454kM265767c, this);
        } while (!z14);
        return size - size();
    }

    @Override // java.util.List
    public final /* bridge */ T remove(int i14) {
        return m265894o(i14);
    }

    @Override // java.util.List, java.util.Collection
    public boolean removeAll(@NotNull Collection<? extends Object> elements) {
        int modification;
        InterfaceC61733e<T> interfaceC61733eM265898i;
        boolean z14;
        AbstractC84454k abstractC84454kM265767c;
        do {
            synchronized (C84468w.f348086a) {
                AbstractC84451i0 firstStateRecord = getFirstStateRecord();
                Intrinsics.m123813h(firstStateRecord, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                a aVar = (a) C84461p.m265818F((a) firstStateRecord);
                modification = aVar.getModification();
                interfaceC61733eM265898i = aVar.m265898i();
                Unit unit = Unit.f159932a;
            }
            Intrinsics.m123812g(interfaceC61733eM265898i);
            InterfaceC61733e<T> interfaceC61733eRemoveAll = interfaceC61733eM265898i.removeAll((Collection<? extends T>) elements);
            z14 = false;
            if (Intrinsics.m123810e(interfaceC61733eRemoveAll, interfaceC61733eM265898i)) {
                return false;
            }
            AbstractC84451i0 firstStateRecord2 = getFirstStateRecord();
            Intrinsics.m123813h(firstStateRecord2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            a aVar2 = (a) firstStateRecord2;
            C84461p.m265822J();
            synchronized (C84461p.m265821I()) {
                abstractC84454kM265767c = AbstractC84454k.INSTANCE.m265767c();
                a aVar3 = (a) C84461p.m265854h0(aVar2, this, abstractC84454kM265767c);
                synchronized (C84468w.f348086a) {
                    if (aVar3.getModification() == modification) {
                        aVar3.m265901l(interfaceC61733eRemoveAll);
                        aVar3.m265903n(aVar3.getStructuralChange() + 1);
                        aVar3.m265902m(aVar3.getModification() + 1);
                        z14 = true;
                    }
                }
            }
            C84461p.m265829Q(abstractC84454kM265767c, this);
        } while (!z14);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public boolean retainAll(@NotNull Collection<? extends Object> elements) {
        return m265893n(new c(elements));
    }

    @NotNull
    /* renamed from: s */
    public final List<T> m265897s() {
        return m265890b().m265898i();
    }

    @Override // java.util.List
    public T set(int index, T element) {
        int modification;
        InterfaceC61733e<T> interfaceC61733eM265898i;
        AbstractC84454k abstractC84454kM265767c;
        boolean z14;
        T t14 = get(index);
        do {
            synchronized (C84468w.f348086a) {
                AbstractC84451i0 firstStateRecord = getFirstStateRecord();
                Intrinsics.m123813h(firstStateRecord, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                a aVar = (a) C84461p.m265818F((a) firstStateRecord);
                modification = aVar.getModification();
                interfaceC61733eM265898i = aVar.m265898i();
                Unit unit = Unit.f159932a;
            }
            Intrinsics.m123812g(interfaceC61733eM265898i);
            InterfaceC61733e<T> interfaceC61733e = interfaceC61733eM265898i.set(index, (int) element);
            if (Intrinsics.m123810e(interfaceC61733e, interfaceC61733eM265898i)) {
                return t14;
            }
            AbstractC84451i0 firstStateRecord2 = getFirstStateRecord();
            Intrinsics.m123813h(firstStateRecord2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            a aVar2 = (a) firstStateRecord2;
            C84461p.m265822J();
            synchronized (C84461p.m265821I()) {
                abstractC84454kM265767c = AbstractC84454k.INSTANCE.m265767c();
                a aVar3 = (a) C84461p.m265854h0(aVar2, this, abstractC84454kM265767c);
                synchronized (C84468w.f348086a) {
                    if (aVar3.getModification() == modification) {
                        aVar3.m265901l(interfaceC61733e);
                        z14 = true;
                        aVar3.m265902m(aVar3.getModification() + 1);
                    } else {
                        z14 = false;
                    }
                }
            }
            C84461p.m265829Q(abstractC84454kM265767c, this);
        } while (!z14);
        return t14;
    }

    @Override // java.util.List, java.util.Collection
    public final /* bridge */ int size() {
        return m265891j();
    }

    @Override // java.util.List
    @NotNull
    public List<T> subList(int fromIndex, int toIndex) {
        if (!(fromIndex >= 0 && fromIndex <= toIndex && toIndex <= size())) {
            C53476o1.m167579a("fromIndex or toIndex are out of bounds");
        }
        return new C84453j0(this, fromIndex, toIndex);
    }

    @Override // java.util.List, java.util.Collection
    public Object[] toArray() {
        return CollectionToArray.m123798a(this);
    }

    @NotNull
    public String toString() {
        AbstractC84451i0 firstStateRecord = getFirstStateRecord();
        Intrinsics.m123813h(firstStateRecord, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        return "SnapshotStateList(value=" + ((a) C84461p.m265818F((a) firstStateRecord)).m265898i() + ")@" + hashCode();
    }

    @Override // java.util.List, java.util.Collection
    public boolean addAll(@NotNull Collection<? extends T> elements) {
        int modification;
        InterfaceC61733e<T> interfaceC61733eM265898i;
        boolean z14;
        AbstractC84454k abstractC84454kM265767c;
        do {
            synchronized (C84468w.f348086a) {
                AbstractC84451i0 firstStateRecord = getFirstStateRecord();
                Intrinsics.m123813h(firstStateRecord, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                a aVar = (a) C84461p.m265818F((a) firstStateRecord);
                modification = aVar.getModification();
                interfaceC61733eM265898i = aVar.m265898i();
                Unit unit = Unit.f159932a;
            }
            Intrinsics.m123812g(interfaceC61733eM265898i);
            InterfaceC61733e<T> interfaceC61733eAddAll = interfaceC61733eM265898i.addAll(elements);
            z14 = false;
            if (Intrinsics.m123810e(interfaceC61733eAddAll, interfaceC61733eM265898i)) {
                return false;
            }
            AbstractC84451i0 firstStateRecord2 = getFirstStateRecord();
            Intrinsics.m123813h(firstStateRecord2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            a aVar2 = (a) firstStateRecord2;
            C84461p.m265822J();
            synchronized (C84461p.m265821I()) {
                abstractC84454kM265767c = AbstractC84454k.INSTANCE.m265767c();
                a aVar3 = (a) C84461p.m265854h0(aVar2, this, abstractC84454kM265767c);
                synchronized (C84468w.f348086a) {
                    if (aVar3.getModification() == modification) {
                        aVar3.m265901l(interfaceC61733eAddAll);
                        aVar3.m265903n(aVar3.getStructuralChange() + 1);
                        aVar3.m265902m(aVar3.getModification() + 1);
                        z14 = true;
                    }
                }
            }
            C84461p.m265829Q(abstractC84454kM265767c, this);
        } while (!z14);
        return true;
    }

    @Override // java.util.List
    @NotNull
    public ListIterator<T> listIterator(int index) {
        return new C84437b0(this, index);
    }

    @Override // java.util.List, java.util.Collection
    public boolean remove(Object element) {
        int modification;
        InterfaceC61733e<T> interfaceC61733eM265898i;
        boolean z14;
        AbstractC84454k abstractC84454kM265767c;
        do {
            synchronized (C84468w.f348086a) {
                AbstractC84451i0 firstStateRecord = getFirstStateRecord();
                Intrinsics.m123813h(firstStateRecord, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                a aVar = (a) C84461p.m265818F((a) firstStateRecord);
                modification = aVar.getModification();
                interfaceC61733eM265898i = aVar.m265898i();
                Unit unit = Unit.f159932a;
            }
            Intrinsics.m123812g(interfaceC61733eM265898i);
            InterfaceC61733e<T> interfaceC61733eRemove = interfaceC61733eM265898i.remove((InterfaceC61733e<T>) element);
            z14 = false;
            if (Intrinsics.m123810e(interfaceC61733eRemove, interfaceC61733eM265898i)) {
                return false;
            }
            AbstractC84451i0 firstStateRecord2 = getFirstStateRecord();
            Intrinsics.m123813h(firstStateRecord2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            a aVar2 = (a) firstStateRecord2;
            C84461p.m265822J();
            synchronized (C84461p.m265821I()) {
                abstractC84454kM265767c = AbstractC84454k.INSTANCE.m265767c();
                a aVar3 = (a) C84461p.m265854h0(aVar2, this, abstractC84454kM265767c);
                synchronized (C84468w.f348086a) {
                    if (aVar3.getModification() == modification) {
                        aVar3.m265901l(interfaceC61733eRemove);
                        aVar3.m265903n(aVar3.getStructuralChange() + 1);
                        aVar3.m265902m(aVar3.getModification() + 1);
                        z14 = true;
                    }
                }
            }
            C84461p.m265829Q(abstractC84454kM265767c, this);
        } while (!z14);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        return (T[]) CollectionToArray.m123799b(this, tArr);
    }

    @Override // java.util.List
    public void add(int index, T element) {
        int modification;
        InterfaceC61733e<T> interfaceC61733eM265898i;
        AbstractC84454k abstractC84454kM265767c;
        boolean z14;
        do {
            synchronized (C84468w.f348086a) {
                AbstractC84451i0 firstStateRecord = getFirstStateRecord();
                Intrinsics.m123813h(firstStateRecord, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                a aVar = (a) C84461p.m265818F((a) firstStateRecord);
                modification = aVar.getModification();
                interfaceC61733eM265898i = aVar.m265898i();
                Unit unit = Unit.f159932a;
            }
            Intrinsics.m123812g(interfaceC61733eM265898i);
            InterfaceC61733e<T> interfaceC61733eAdd = interfaceC61733eM265898i.add(index, (int) element);
            if (Intrinsics.m123810e(interfaceC61733eAdd, interfaceC61733eM265898i)) {
                return;
            }
            AbstractC84451i0 firstStateRecord2 = getFirstStateRecord();
            Intrinsics.m123813h(firstStateRecord2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            a aVar2 = (a) firstStateRecord2;
            C84461p.m265822J();
            synchronized (C84461p.m265821I()) {
                abstractC84454kM265767c = AbstractC84454k.INSTANCE.m265767c();
                a aVar3 = (a) C84461p.m265854h0(aVar2, this, abstractC84454kM265767c);
                synchronized (C84468w.f348086a) {
                    if (aVar3.getModification() == modification) {
                        aVar3.m265901l(interfaceC61733eAdd);
                        z14 = true;
                        aVar3.m265903n(aVar3.getStructuralChange() + 1);
                        aVar3.m265902m(aVar3.getModification() + 1);
                    } else {
                        z14 = false;
                    }
                }
            }
            C84461p.m265829Q(abstractC84454kM265767c, this);
        } while (!z14);
    }
}
