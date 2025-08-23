package kotlin.reflect.jvm.internal.impl.protobuf;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* loaded from: classes11.dex */
public class LazyStringArrayList extends AbstractList<String> implements RandomAccess, LazyStringList {

    /* renamed from: e */
    public static final LazyStringList f163051e = new LazyStringArrayList().mo128191d();

    /* renamed from: d */
    public final List<Object> f163052d;

    public LazyStringArrayList() {
        this.f163052d = new ArrayList();
    }

    /* renamed from: i */
    public static ByteString m128188i(Object obj) {
        return obj instanceof ByteString ? (ByteString) obj : obj instanceof String ? ByteString.m127954m((String) obj) : ByteString.m127952k((byte[]) obj);
    }

    /* renamed from: j */
    public static String m128189j(Object obj) {
        return obj instanceof String ? (String) obj : obj instanceof ByteString ? ((ByteString) obj).m127959D() : Internal.m128170b((byte[]) obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends String> collection) {
        return addAll(size(), collection);
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void add(int i14, String str) {
        this.f163052d.add(i14, str);
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        this.f163052d.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.LazyStringList
    /* renamed from: d */
    public LazyStringList mo128191d() {
        return new UnmodifiableLazyStringList(this);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.LazyStringList
    /* renamed from: e */
    public List<?> mo128192e() {
        return Collections.unmodifiableList(this.f163052d);
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public String get(int i14) {
        Object obj = this.f163052d.get(i14);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof ByteString) {
            ByteString byteString = (ByteString) obj;
            String strM127959D = byteString.m127959D();
            if (byteString.mo127967s()) {
                this.f163052d.set(i14, strM127959D);
            }
            return strM127959D;
        }
        byte[] bArr = (byte[]) obj;
        String strM128170b = Internal.m128170b(bArr);
        if (Internal.m128169a(bArr)) {
            this.f163052d.set(i14, strM128170b);
        }
        return strM128170b;
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public String remove(int i14) {
        Object objRemove = this.f163052d.remove(i14);
        ((AbstractList) this).modCount++;
        return m128189j(objRemove);
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public String set(int i14, String str) {
        return m128189j(this.f163052d.set(i14, str));
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.LazyStringList
    /* renamed from: o0 */
    public ByteString mo128196o0(int i14) {
        Object obj = this.f163052d.get(i14);
        ByteString byteStringM128188i = m128188i(obj);
        if (byteStringM128188i != obj) {
            this.f163052d.set(i14, byteStringM128188i);
        }
        return byteStringM128188i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f163052d.size();
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.LazyStringList
    /* renamed from: t0 */
    public void mo128197t0(ByteString byteString) {
        this.f163052d.add(byteString);
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int i14, Collection<? extends String> collection) {
        if (collection instanceof LazyStringList) {
            collection = ((LazyStringList) collection).mo128192e();
        }
        boolean zAddAll = this.f163052d.addAll(i14, collection);
        ((AbstractList) this).modCount++;
        return zAddAll;
    }

    public LazyStringArrayList(LazyStringList lazyStringList) {
        this.f163052d = new ArrayList(lazyStringList.size());
        addAll(lazyStringList);
    }
}
