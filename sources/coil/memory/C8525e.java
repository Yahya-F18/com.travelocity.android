package coil.memory;

import android.graphics.Bitmap;
import androidx.collection.C1738a0;
import coil.memory.MemoryCache;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.BranchConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p615t9.C71903a;

/* compiled from: StrongMemoryCache.kt */
@Metadata(m122959d1 = {"\u0000G\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\b\b*\u0001\u001c\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0019B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ3\u0010\u0014\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\r2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000fH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001bR\u0014\u0010\u001e\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001dR\u0014\u0010!\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u0014\u0010\u0003\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010 ¨\u0006#"}, m122960d2 = {"Lcoil/memory/e;", "Lcoil/memory/g;", "", "maxSize", "Lcoil/memory/h;", "weakMemoryCache", "<init>", "(ILcoil/memory/h;)V", "Lcoil/memory/MemoryCache$Key;", Element.JSON_PROPERTY_KEY, "Lcoil/memory/MemoryCache$b;", "b", "(Lcoil/memory/MemoryCache$Key;)Lcoil/memory/MemoryCache$b;", "Landroid/graphics/Bitmap;", "bitmap", "", "", "", "extras", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lcoil/memory/MemoryCache$Key;Landroid/graphics/Bitmap;Ljava/util/Map;)V", "e", "()V", BranchConstants.BRANCH_EVENT_LEVEL, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)V", "Lcoil/memory/h;", "coil/memory/e$b", "Lcoil/memory/e$b;", "cache", "g", "()I", "size", PhoneLaunchActivity.TAG, "coil-base_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: coil.memory.e */
/* loaded from: classes12.dex */
public final class C8525e implements InterfaceC8527g {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC8528h weakMemoryCache;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final b cache;

    /* compiled from: StrongMemoryCache.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\r\b\u0002\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\rR#\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lcoil/memory/e$a;", "", "Landroid/graphics/Bitmap;", "bitmap", "", "", "extras", "", "size", "<init>", "(Landroid/graphics/Bitmap;Ljava/util/Map;I)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroid/graphics/Bitmap;", "()Landroid/graphics/Bitmap;", "b", "Ljava/util/Map;", "()Ljava/util/Map;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "I", "()I", "coil-base_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: coil.memory.e$a */
    public static final class a {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final Bitmap bitmap;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final Map<String, Object> extras;

        /* renamed from: c, reason: from kotlin metadata */
        public final int size;

        public a(@NotNull Bitmap bitmap, @NotNull Map<String, ? extends Object> map, int i14) {
            this.bitmap = bitmap;
            this.extras = map;
            this.size = i14;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Bitmap getBitmap() {
            return this.bitmap;
        }

        @NotNull
        /* renamed from: b */
        public final Map<String, Object> m34637b() {
            return this.extras;
        }

        /* renamed from: c, reason: from getter */
        public final int getSize() {
            return this.size;
        }
    }

    /* compiled from: StrongMemoryCache.kt */
    @Metadata(m122959d1 = {"\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0007\u0010\bJ1\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00032\b\u0010\f\u001a\u0004\u0018\u00010\u0003H\u0014¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"coil/memory/e$b", "Landroidx/collection/a0;", "Lcoil/memory/MemoryCache$Key;", "Lcoil/memory/e$a;", Element.JSON_PROPERTY_KEY, "value", "", "b", "(Lcoil/memory/MemoryCache$Key;Lcoil/memory/e$a;)I", "", "evicted", "oldValue", "newValue", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ZLcoil/memory/MemoryCache$Key;Lcoil/memory/e$a;Lcoil/memory/e$a;)V", "coil-base_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: coil.memory.e$b */
    public static final class b extends C1738a0<MemoryCache.Key, a> {

        /* renamed from: b */
        public final /* synthetic */ C8525e f43455b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i14, C8525e c8525e) {
            super(i14);
            this.f43455b = c8525e;
        }

        @Override // androidx.collection.C1738a0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void entryRemoved(boolean evicted, @NotNull MemoryCache.Key key, @NotNull a oldValue, a newValue) {
            this.f43455b.weakMemoryCache.mo34623c(key, oldValue.getBitmap(), oldValue.m34637b(), oldValue.getSize());
        }

        @Override // androidx.collection.C1738a0
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public int sizeOf(@NotNull MemoryCache.Key key, @NotNull a value) {
            return value.getSize();
        }
    }

    public C8525e(int i14, @NotNull InterfaceC8528h interfaceC8528h) {
        this.weakMemoryCache = interfaceC8528h;
        this.cache = new b(i14, this);
    }

    @Override // coil.memory.InterfaceC8527g
    /* renamed from: a */
    public void mo34618a(int level) {
        if (level >= 40) {
            m34633e();
        } else {
            if (10 > level || level >= 20) {
                return;
            }
            this.cache.trimToSize(m34635g() / 2);
        }
    }

    @Override // coil.memory.InterfaceC8527g
    /* renamed from: b */
    public MemoryCache.Value mo34619b(@NotNull MemoryCache.Key key) {
        a aVar = this.cache.get(key);
        if (aVar != null) {
            return new MemoryCache.Value(aVar.getBitmap(), aVar.m34637b());
        }
        return null;
    }

    @Override // coil.memory.InterfaceC8527g
    /* renamed from: c */
    public void mo34620c(@NotNull MemoryCache.Key key, @NotNull Bitmap bitmap, @NotNull Map<String, ? extends Object> extras) {
        int iM224426a = C71903a.m224426a(bitmap);
        if (iM224426a <= m34634f()) {
            this.cache.put(key, new a(bitmap, extras, iM224426a));
        } else {
            this.cache.remove(key);
            this.weakMemoryCache.mo34623c(key, bitmap, extras, iM224426a);
        }
    }

    /* renamed from: e */
    public void m34633e() {
        this.cache.evictAll();
    }

    /* renamed from: f */
    public int m34634f() {
        return this.cache.maxSize();
    }

    /* renamed from: g */
    public int m34635g() {
        return this.cache.size();
    }
}
