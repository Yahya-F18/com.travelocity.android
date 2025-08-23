package coil.memory;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import coil.memory.MemoryCache;
import coil.request.SuccessResult;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;
import p265g9.InterfaceC29137c;
import p265g9.InterfaceC29139e;
import p283h9.C31555f;
import p283h9.EnumC31553d;
import p375k9.C38883a;
import p375k9.InterfaceC38884b;
import p469o9.C57178i;
import p469o9.C57182m;
import p469o9.C57185p;
import p509p9.AbstractC59710c;
import p509p9.C59709b;
import p509p9.EnumC59715h;
import p509p9.Size;
import p568r9.InterfaceC63881c;
import p615t9.C71903a;
import p615t9.C71913k;
import p615t9.C71915m;
import p615t9.InterfaceC71921s;

/* compiled from: MemoryCacheService.kt */
@Metadata(m122959d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0000\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001aB!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ/\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013J/\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u001a\u0010\u001bJ7\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ'\u0010\"\u001a\u00020\u001d2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#J-\u0010'\u001a\u00020&2\u0006\u0010%\u001a\u00020$2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u0019¢\u0006\u0004\b'\u0010(J7\u0010)\u001a\u00020\u001d2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b)\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010*R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u0010/\u001a\u00020\u001d*\u00020\u00198BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b-\u0010.R\u001a\u00102\u001a\u0004\u0018\u000100*\u00020\u00198BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b+\u00101¨\u00063"}, m122960d2 = {"Lcoil/memory/c;", "", "Lg9/e;", "imageLoader", "Lo9/p;", "requestService", "Lt9/s;", "logger", "<init>", "(Lg9/e;Lo9/p;Lt9/s;)V", "Lo9/i;", ReqResponseLog.KEY_REQUEST, "mappedData", "Lo9/m;", UrlParamsAndKeys.optionsParam, "Lg9/c;", "eventListener", "Lcoil/memory/MemoryCache$Key;", PhoneLaunchActivity.TAG, "(Lo9/i;Ljava/lang/Object;Lo9/m;Lg9/c;)Lcoil/memory/MemoryCache$Key;", "cacheKey", "Lp9/i;", "size", "Lp9/h;", "scale", "Lcoil/memory/MemoryCache$b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lo9/i;Lcoil/memory/MemoryCache$Key;Lp9/i;Lp9/h;)Lcoil/memory/MemoryCache$b;", "cacheValue", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lo9/i;Lcoil/memory/MemoryCache$Key;Lcoil/memory/MemoryCache$b;Lp9/i;Lp9/h;)Z", "Lk9/a$b;", "result", "h", "(Lcoil/memory/MemoryCache$Key;Lo9/i;Lk9/a$b;)Z", "Lk9/b$a;", Constants.HOTEL_FILTER_CHAIN, "Lcoil/request/SuccessResult;", "g", "(Lk9/b$a;Lo9/i;Lcoil/memory/MemoryCache$Key;Lcoil/memory/MemoryCache$b;)Lcoil/request/SuccessResult;", "e", "Lg9/e;", "b", "Lo9/p;", "d", "(Lcoil/memory/MemoryCache$b;)Z", "isSampled", "", "(Lcoil/memory/MemoryCache$b;)Ljava/lang/String;", "diskCacheKey", "coil-base_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: coil.memory.c */
/* loaded from: classes12.dex */
public final class C8523c {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC29139e imageLoader;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C57185p requestService;

    public C8523c(@NotNull InterfaceC29139e interfaceC29139e, @NotNull C57185p c57185p, InterfaceC71921s interfaceC71921s) {
        this.imageLoader = interfaceC29139e;
        this.requestService = c57185p;
    }

    /* renamed from: a */
    public final MemoryCache.Value m34624a(@NotNull C57178i request, @NotNull MemoryCache.Key cacheKey, @NotNull Size size, @NotNull EnumC59715h scale) {
        if (!request.getMemoryCachePolicy().getReadEnabled()) {
            return null;
        }
        MemoryCache memoryCacheMo86758e = this.imageLoader.mo86758e();
        MemoryCache.Value valueMo34608b = memoryCacheMo86758e != null ? memoryCacheMo86758e.mo34608b(cacheKey) : null;
        if (valueMo34608b == null || !m34626c(request, cacheKey, valueMo34608b, size, scale)) {
            return null;
        }
        return valueMo34608b;
    }

    /* renamed from: b */
    public final String m34625b(MemoryCache.Value value) {
        Object obj = value.m34617b().get("coil#disk_cache_key");
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    /* renamed from: c */
    public final boolean m34626c(@NotNull C57178i request, @NotNull MemoryCache.Key cacheKey, @NotNull MemoryCache.Value cacheValue, @NotNull Size size, @NotNull EnumC59715h scale) {
        if (this.requestService.m178304c(request, C71903a.m224428c(cacheValue.getBitmap()))) {
            return m34628e(request, cacheKey, cacheValue, size, scale);
        }
        return false;
    }

    /* renamed from: d */
    public final boolean m34627d(MemoryCache.Value value) {
        Object obj = value.m34617b().get("coil#is_sampled");
        Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    /* renamed from: e */
    public final boolean m34628e(C57178i request, MemoryCache.Key cacheKey, MemoryCache.Value cacheValue, Size size, EnumC59715h scale) {
        double d14;
        boolean zM34627d = m34627d(cacheValue);
        if (C59709b.m186674b(size)) {
            return !zM34627d;
        }
        String str = cacheKey.m34612c().get("coil#transformation_size");
        if (str != null) {
            return Intrinsics.m123810e(str, size.toString());
        }
        int width = cacheValue.getBitmap().getWidth();
        int height = cacheValue.getBitmap().getHeight();
        AbstractC59710c abstractC59710cM186681d = size.m186681d();
        int i14 = abstractC59710cM186681d instanceof AbstractC59710c.a ? ((AbstractC59710c.a) abstractC59710cM186681d).px : Integer.MAX_VALUE;
        AbstractC59710c abstractC59710cM186680c = size.m186680c();
        int i15 = abstractC59710cM186680c instanceof AbstractC59710c.a ? ((AbstractC59710c.a) abstractC59710cM186680c).px : Integer.MAX_VALUE;
        double dM93750c = C31555f.m93750c(width, height, i14, i15, scale);
        boolean zM224452a = C71913k.m224452a(request);
        if (!zM224452a) {
            d14 = 1.0d;
            if ((!C71915m.m224477s(i14) && Math.abs(i14 - width) > 1) || (!C71915m.m224477s(i15) && Math.abs(i15 - height) > 1)) {
            }
        }
        double dM123972j = C41123b.m123972j(dM93750c, 1.0d);
        d14 = 1.0d;
        if (Math.abs(i14 - (width * dM123972j)) <= 1.0d || Math.abs(i15 - (dM123972j * height)) <= 1.0d) {
            return true;
        }
        if (dM93750c == d14 || zM224452a) {
            return dM93750c <= d14 || !zM34627d;
        }
        return false;
    }

    /* renamed from: f */
    public final MemoryCache.Key m34629f(@NotNull C57178i request, @NotNull Object mappedData, @NotNull C57182m options, @NotNull InterfaceC29137c eventListener) {
        MemoryCache.Key memoryCacheKey = request.getMemoryCacheKey();
        if (memoryCacheKey != null) {
            return memoryCacheKey;
        }
        eventListener.m86739g(request, mappedData);
        String strM86720f = this.imageLoader.getComponents().m86720f(mappedData, options);
        eventListener.m86748p(request, strM86720f);
        if (strM86720f == null) {
            return null;
        }
        List<InterfaceC63881c> listM178227O = request.m178227O();
        Map<String, String> mapM178295j = request.getParameters().m178295j();
        if (listM178227O.isEmpty() && mapM178295j.isEmpty()) {
            return new MemoryCache.Key(strM86720f, null, 2, null);
        }
        Map mapM123589B = C41077t.m123589B(mapM178295j);
        if (!listM178227O.isEmpty()) {
            List<InterfaceC63881c> listM178227O2 = request.m178227O();
            int size = listM178227O2.size();
            for (int i14 = 0; i14 < size; i14++) {
                mapM123589B.put("coil#transformation_" + i14, listM178227O2.get(i14).m198696a());
            }
            mapM123589B.put("coil#transformation_size", options.getSize().toString());
        }
        return new MemoryCache.Key(strM86720f, mapM123589B);
    }

    @NotNull
    /* renamed from: g */
    public final SuccessResult m34630g(@NotNull InterfaceC38884b.a chain, @NotNull C57178i request, @NotNull MemoryCache.Key cacheKey, @NotNull MemoryCache.Value cacheValue) {
        return new SuccessResult(new BitmapDrawable(request.getContext().getResources(), cacheValue.getBitmap()), request, EnumC31553d.MEMORY_CACHE, cacheKey, m34625b(cacheValue), m34627d(cacheValue), C71915m.m224478t(chain));
    }

    /* renamed from: h */
    public final boolean m34631h(MemoryCache.Key cacheKey, @NotNull C57178i request, @NotNull C38883a.b result) {
        MemoryCache memoryCacheMo86758e;
        Bitmap bitmap;
        if (request.getMemoryCachePolicy().getWriteEnabled() && (memoryCacheMo86758e = this.imageLoader.mo86758e()) != null && cacheKey != null) {
            Drawable drawable = result.getDrawable();
            BitmapDrawable bitmapDrawable = drawable instanceof BitmapDrawable ? (BitmapDrawable) drawable : null;
            if (bitmapDrawable != null && (bitmap = bitmapDrawable.getBitmap()) != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("coil#is_sampled", Boolean.valueOf(result.getIsSampled()));
                String diskCacheKey = result.getDiskCacheKey();
                if (diskCacheKey != null) {
                    linkedHashMap.put("coil#disk_cache_key", diskCacheKey);
                }
                memoryCacheMo86758e.mo34609c(cacheKey, new MemoryCache.Value(bitmap, linkedHashMap));
                return true;
            }
        }
        return false;
    }
}
