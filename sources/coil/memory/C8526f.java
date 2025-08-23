package coil.memory;

import android.graphics.Bitmap;
import coil.memory.MemoryCache;
import com.expedia.bookings.utils.BranchConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: WeakMemoryCache.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000 \u00122\u00020\u0001:\u0002\u0015\u0007B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ;\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0017\u0010\u0003J\u000f\u0010\u0018\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0018\u0010\u0003R\\\u0010\"\u001a>\u0012\u0004\u0012\u00020\u0004\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u001b0\u001aj\b\u0012\u0004\u0012\u00020\u001b`\u001c0\u0019j\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u001b0\u001aj\b\u0012\u0004\u0012\u00020\u001b`\u001c`\u001d8\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\u0015\u0010\u001e\u0012\u0004\b!\u0010\u0003\u001a\u0004\b\u001f\u0010 R\u0016\u0010$\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010#¨\u0006%"}, m122960d2 = {"Lcoil/memory/f;", "Lcoil/memory/h;", "<init>", "()V", "Lcoil/memory/MemoryCache$Key;", Element.JSON_PROPERTY_KEY, "Lcoil/memory/MemoryCache$b;", "b", "(Lcoil/memory/MemoryCache$Key;)Lcoil/memory/MemoryCache$b;", "Landroid/graphics/Bitmap;", "bitmap", "", "", "", "extras", "", "size", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lcoil/memory/MemoryCache$Key;Landroid/graphics/Bitmap;Ljava/util/Map;I)V", BranchConstants.BRANCH_EVENT_LEVEL, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)V", "d", "e", "Ljava/util/LinkedHashMap;", "Ljava/util/ArrayList;", "Lcoil/memory/f$b;", "Lkotlin/collections/ArrayList;", "Lkotlin/collections/LinkedHashMap;", "Ljava/util/LinkedHashMap;", "getCache$coil_base_release", "()Ljava/util/LinkedHashMap;", "getCache$coil_base_release$annotations", "cache", "I", "operationsSinceCleanUp", "coil-base_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: coil.memory.f */
/* loaded from: classes12.dex */
public final class C8526f implements InterfaceC8528h {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final LinkedHashMap<MemoryCache.Key, ArrayList<b>> cache = new LinkedHashMap<>();

    /* renamed from: b, reason: from kotlin metadata */
    public int operationsSinceCleanUp;

    /* compiled from: WeakMemoryCache.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0001\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\r\u0010\u0013R#\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u000e\u001a\u0004\b\u0016\u0010\u0010¨\u0006\u0017"}, m122960d2 = {"Lcoil/memory/f$b;", "", "", "identityHashCode", "Ljava/lang/ref/WeakReference;", "Landroid/graphics/Bitmap;", "bitmap", "", "", "extras", "size", "<init>", "(ILjava/lang/ref/WeakReference;Ljava/util/Map;I)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()I", "b", "Ljava/lang/ref/WeakReference;", "()Ljava/lang/ref/WeakReference;", "Ljava/util/Map;", "()Ljava/util/Map;", "d", "coil-base_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: coil.memory.f$b */
    public static final class b {

        /* renamed from: a, reason: from kotlin metadata */
        public final int identityHashCode;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final WeakReference<Bitmap> bitmap;

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final Map<String, Object> extras;

        /* renamed from: d, reason: from kotlin metadata */
        public final int size;

        public b(int i14, @NotNull WeakReference<Bitmap> weakReference, @NotNull Map<String, ? extends Object> map, int i15) {
            this.identityHashCode = i14;
            this.bitmap = weakReference;
            this.extras = map;
            this.size = i15;
        }

        @NotNull
        /* renamed from: a */
        public final WeakReference<Bitmap> m34643a() {
            return this.bitmap;
        }

        @NotNull
        /* renamed from: b */
        public final Map<String, Object> m34644b() {
            return this.extras;
        }

        /* renamed from: c, reason: from getter */
        public final int getIdentityHashCode() {
            return this.identityHashCode;
        }

        /* renamed from: d, reason: from getter */
        public final int getSize() {
            return this.size;
        }
    }

    @Override // coil.memory.InterfaceC8528h
    /* renamed from: a */
    public synchronized void mo34621a(int level) {
        if (level >= 10 && level != 20) {
            m34641d();
        }
    }

    @Override // coil.memory.InterfaceC8528h
    /* renamed from: b */
    public synchronized MemoryCache.Value mo34622b(@NotNull MemoryCache.Key key) {
        try {
            ArrayList<b> arrayList = this.cache.get(key);
            MemoryCache.Value c8520b = null;
            if (arrayList == null) {
                return null;
            }
            int size = arrayList.size();
            int i14 = 0;
            while (true) {
                if (i14 >= size) {
                    break;
                }
                b bVar = arrayList.get(i14);
                Bitmap bitmap = bVar.m34643a().get();
                MemoryCache.Value c8520b2 = bitmap != null ? new MemoryCache.Value(bitmap, bVar.m34644b()) : null;
                if (c8520b2 != null) {
                    c8520b = c8520b2;
                    break;
                }
                i14++;
            }
            m34642e();
            return c8520b;
        } catch (Throwable th4) {
            throw th4;
        }
    }

    @Override // coil.memory.InterfaceC8528h
    /* renamed from: c */
    public synchronized void mo34623c(@NotNull MemoryCache.Key key, @NotNull Bitmap bitmap, @NotNull Map<String, ? extends Object> extras, int size) {
        try {
            LinkedHashMap<MemoryCache.Key, ArrayList<b>> linkedHashMap = this.cache;
            ArrayList<b> arrayList = linkedHashMap.get(key);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                linkedHashMap.put(key, arrayList);
            }
            ArrayList<b> arrayList2 = arrayList;
            int iIdentityHashCode = System.identityHashCode(bitmap);
            b bVar = new b(iIdentityHashCode, new WeakReference(bitmap), extras, size);
            int size2 = arrayList2.size();
            int i14 = 0;
            while (true) {
                if (i14 >= size2) {
                    arrayList2.add(bVar);
                    break;
                }
                b bVar2 = arrayList2.get(i14);
                if (size < bVar2.getSize()) {
                    i14++;
                } else if (bVar2.getIdentityHashCode() == iIdentityHashCode && bVar2.m34643a().get() == bitmap) {
                    arrayList2.set(i14, bVar);
                } else {
                    arrayList2.add(i14, bVar);
                }
            }
            m34642e();
        } catch (Throwable th4) {
            throw th4;
        }
    }

    /* renamed from: d */
    public final void m34641d() {
        WeakReference<Bitmap> weakReferenceM34643a;
        this.operationsSinceCleanUp = 0;
        Iterator<ArrayList<b>> it = this.cache.values().iterator();
        while (it.hasNext()) {
            ArrayList<b> next = it.next();
            if (next.size() <= 1) {
                b bVar = (b) CollectionsKt.firstOrNull(next);
                if (((bVar == null || (weakReferenceM34643a = bVar.m34643a()) == null) ? null : weakReferenceM34643a.get()) == null) {
                    it.remove();
                }
            } else {
                int size = next.size();
                int i14 = 0;
                for (int i15 = 0; i15 < size; i15++) {
                    int i16 = i15 - i14;
                    if (next.get(i16).m34643a().get() == null) {
                        next.remove(i16);
                        i14++;
                    }
                }
                if (next.isEmpty()) {
                    it.remove();
                }
            }
        }
    }

    /* renamed from: e */
    public final void m34642e() {
        int i14 = this.operationsSinceCleanUp;
        this.operationsSinceCleanUp = i14 + 1;
        if (i14 >= 10) {
            m34641d();
        }
    }
}
