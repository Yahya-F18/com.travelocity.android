package coil.request;

import android.graphics.drawable.Drawable;
import coil.memory.MemoryCache;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.CarConstants;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p283h9.EnumC31553d;
import p469o9.AbstractC57179j;
import p469o9.C57178i;

/* compiled from: ImageResult.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0017\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0096\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001f\u0010!\u001a\u0004\b\"\u0010#R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b\r\u0010*R\u0017\u0010\u000e\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b+\u0010)\u001a\u0004\b$\u0010*¨\u0006,"}, m122960d2 = {"Lcoil/request/SuccessResult;", "Lo9/j;", "Landroid/graphics/drawable/Drawable;", CarConstants.KEY_DRAWABLE, "Lo9/i;", ReqResponseLog.KEY_REQUEST, "Lh9/d;", "dataSource", "Lcoil/memory/MemoryCache$Key;", "memoryCacheKey", "", "diskCacheKey", "", "isSampled", "isPlaceholderCached", "<init>", "(Landroid/graphics/drawable/Drawable;Lo9/i;Lh9/d;Lcoil/memory/MemoryCache$Key;Ljava/lang/String;ZZ)V", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Landroid/graphics/drawable/Drawable;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Landroid/graphics/drawable/Drawable;", "Lo9/i;", "b", "()Lo9/i;", "Lh9/d;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lh9/d;", "Lcoil/memory/MemoryCache$Key;", "getMemoryCacheKey", "()Lcoil/memory/MemoryCache$Key;", "d", "Ljava/lang/String;", "getDiskCacheKey", "()Ljava/lang/String;", "e", "Z", "()Z", PhoneLaunchActivity.TAG, "coil-base_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* loaded from: classes12.dex */
public final class SuccessResult extends AbstractC57179j {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C57178i request;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final EnumC31553d dataSource;

    /* renamed from: c, reason: from kotlin metadata */
    public final MemoryCache.Key memoryCacheKey;

    /* renamed from: d, reason: from kotlin metadata */
    public final String diskCacheKey;

    @NotNull
    private final Drawable drawable;

    /* renamed from: e, reason: from kotlin metadata */
    public final boolean isSampled;

    /* renamed from: f, reason: from kotlin metadata */
    public final boolean isPlaceholderCached;

    public SuccessResult(@NotNull Drawable drawable, @NotNull C57178i c57178i, @NotNull EnumC31553d enumC31553d, MemoryCache.Key key, String str, boolean z14, boolean z15) {
        super(null);
        this.drawable = drawable;
        this.request = c57178i;
        this.dataSource = enumC31553d;
        this.memoryCacheKey = key;
        this.diskCacheKey = str;
        this.isSampled = z14;
        this.isPlaceholderCached = z15;
    }

    @Override // p469o9.AbstractC57179j
    @NotNull
    /* renamed from: a, reason: from getter */
    public Drawable getDrawable() {
        return this.drawable;
    }

    @Override // p469o9.AbstractC57179j
    @NotNull
    /* renamed from: b, reason: from getter */
    public C57178i getRequest() {
        return this.request;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final EnumC31553d getDataSource() {
        return this.dataSource;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getIsPlaceholderCached() {
        return this.isPlaceholderCached;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SuccessResult)) {
            return false;
        }
        SuccessResult successResult = (SuccessResult) other;
        return Intrinsics.m123810e(getDrawable(), successResult.getDrawable()) && Intrinsics.m123810e(getRequest(), successResult.getRequest()) && this.dataSource == successResult.dataSource && Intrinsics.m123810e(this.memoryCacheKey, successResult.memoryCacheKey) && Intrinsics.m123810e(this.diskCacheKey, successResult.diskCacheKey) && this.isSampled == successResult.isSampled && this.isPlaceholderCached == successResult.isPlaceholderCached;
    }

    public int hashCode() {
        int iHashCode = ((((getDrawable().hashCode() * 31) + getRequest().hashCode()) * 31) + this.dataSource.hashCode()) * 31;
        MemoryCache.Key key = this.memoryCacheKey;
        int iHashCode2 = (iHashCode + (key != null ? key.hashCode() : 0)) * 31;
        String str = this.diskCacheKey;
        return ((((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31) + Boolean.hashCode(this.isSampled)) * 31) + Boolean.hashCode(this.isPlaceholderCached);
    }
}
