package p469o9;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Headers;
import org.jetbrains.annotations.NotNull;
import p509p9.EnumC59715h;
import p509p9.Size;

/* compiled from: Options.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b)\u0018\u00002\u00020\u0001B\u009f\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\f\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0016\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0018\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0018\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0018¢\u0006\u0004\b\u001c\u0010\u001dJ§\u0001\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001a\u001a\u00020\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u0018¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010!\u001a\u00020\f2\b\u0010 \u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b$\u0010%R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b/\u00105\u001a\u0004\b6\u00107R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b+\u00108\u001a\u0004\b-\u00109R\u0017\u0010\u000e\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b'\u00108\u001a\u0004\b1\u00109R\u0017\u0010\u000f\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b:\u00108\u001a\u0004\b;\u00109R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b:\u0010>R\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\b?\u0010AR\u0017\u0010\u0015\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010ER\u0017\u0010\u0017\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\bF\u0010HR\u0017\u0010\u0019\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\b;\u0010I\u001a\u0004\bJ\u0010KR\u0017\u0010\u001a\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\b6\u0010I\u001a\u0004\b<\u0010KR\u0017\u0010\u001b\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\b3\u0010I\u001a\u0004\bB\u0010K¨\u0006L"}, m122960d2 = {"Lo9/m;", "", "Landroid/content/Context;", "context", "Landroid/graphics/Bitmap$Config;", "config", "Landroid/graphics/ColorSpace;", "colorSpace", "Lp9/i;", "size", "Lp9/h;", "scale", "", "allowInexactSize", "allowRgb565", "premultipliedAlpha", "", "diskCacheKey", "Lokhttp3/Headers;", "headers", "Lo9/r;", C20314k.a.f69535g, "Lo9/n;", "parameters", "Lo9/b;", "memoryCachePolicy", "diskCachePolicy", "networkCachePolicy", "<init>", "(Landroid/content/Context;Landroid/graphics/Bitmap$Config;Landroid/graphics/ColorSpace;Lp9/i;Lp9/h;ZZZLjava/lang/String;Lokhttp3/Headers;Lo9/r;Lo9/n;Lo9/b;Lo9/b;Lo9/b;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/content/Context;Landroid/graphics/Bitmap$Config;Landroid/graphics/ColorSpace;Lp9/i;Lp9/h;ZZZLjava/lang/String;Lokhttp3/Headers;Lo9/r;Lo9/n;Lo9/b;Lo9/b;Lo9/b;)Lo9/m;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Landroid/content/Context;", "g", "()Landroid/content/Context;", "b", "Landroid/graphics/Bitmap$Config;", PhoneLaunchActivity.TAG, "()Landroid/graphics/Bitmap$Config;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Landroid/graphics/ColorSpace;", "e", "()Landroid/graphics/ColorSpace;", "d", "Lp9/i;", "o", "()Lp9/i;", "Lp9/h;", "n", "()Lp9/h;", "Z", "()Z", "h", "m", "i", "Ljava/lang/String;", "()Ljava/lang/String;", "j", "Lokhttp3/Headers;", "()Lokhttp3/Headers;", "k", "Lo9/r;", "p", "()Lo9/r;", "l", "Lo9/n;", "()Lo9/n;", "Lo9/b;", "getMemoryCachePolicy", "()Lo9/b;", "coil-base_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: o9.m */
/* loaded from: classes12.dex */
public final class C57182m {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Bitmap.Config config;

    /* renamed from: c, reason: from kotlin metadata */
    public final ColorSpace colorSpace;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Size size;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final EnumC59715h scale;

    /* renamed from: f, reason: from kotlin metadata */
    public final boolean allowInexactSize;

    /* renamed from: g, reason: from kotlin metadata */
    public final boolean allowRgb565;

    /* renamed from: h, reason: from kotlin metadata */
    public final boolean premultipliedAlpha;

    /* renamed from: i, reason: from kotlin metadata */
    public final String diskCacheKey;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Headers headers;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final Tags tags;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final Parameters parameters;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final EnumC57171b memoryCachePolicy;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final EnumC57171b diskCachePolicy;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final EnumC57171b networkCachePolicy;

    public C57182m(@NotNull Context context, @NotNull Bitmap.Config config, ColorSpace colorSpace, @NotNull Size size, @NotNull EnumC59715h enumC59715h, boolean z14, boolean z15, boolean z16, String str, @NotNull Headers headers, @NotNull Tags tags, @NotNull Parameters parameters, @NotNull EnumC57171b enumC57171b, @NotNull EnumC57171b enumC57171b2, @NotNull EnumC57171b enumC57171b3) {
        this.context = context;
        this.config = config;
        this.colorSpace = colorSpace;
        this.size = size;
        this.scale = enumC59715h;
        this.allowInexactSize = z14;
        this.allowRgb565 = z15;
        this.premultipliedAlpha = z16;
        this.diskCacheKey = str;
        this.headers = headers;
        this.tags = tags;
        this.parameters = parameters;
        this.memoryCachePolicy = enumC57171b;
        this.diskCachePolicy = enumC57171b2;
        this.networkCachePolicy = enumC57171b3;
    }

    @NotNull
    /* renamed from: a */
    public final C57182m m178279a(@NotNull Context context, @NotNull Bitmap.Config config, ColorSpace colorSpace, @NotNull Size size, @NotNull EnumC59715h scale, boolean allowInexactSize, boolean allowRgb565, boolean premultipliedAlpha, String diskCacheKey, @NotNull Headers headers, @NotNull Tags tags, @NotNull Parameters parameters, @NotNull EnumC57171b memoryCachePolicy, @NotNull EnumC57171b diskCachePolicy, @NotNull EnumC57171b networkCachePolicy) {
        return new C57182m(context, config, colorSpace, size, scale, allowInexactSize, allowRgb565, premultipliedAlpha, diskCacheKey, headers, tags, parameters, memoryCachePolicy, diskCachePolicy, networkCachePolicy);
    }

    /* renamed from: c, reason: from getter */
    public final boolean getAllowInexactSize() {
        return this.allowInexactSize;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getAllowRgb565() {
        return this.allowRgb565;
    }

    /* renamed from: e, reason: from getter */
    public final ColorSpace getColorSpace() {
        return this.colorSpace;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof C57182m)) {
            return false;
        }
        C57182m c57182m = (C57182m) other;
        return Intrinsics.m123810e(this.context, c57182m.context) && this.config == c57182m.config && Intrinsics.m123810e(this.colorSpace, c57182m.colorSpace) && Intrinsics.m123810e(this.size, c57182m.size) && this.scale == c57182m.scale && this.allowInexactSize == c57182m.allowInexactSize && this.allowRgb565 == c57182m.allowRgb565 && this.premultipliedAlpha == c57182m.premultipliedAlpha && Intrinsics.m123810e(this.diskCacheKey, c57182m.diskCacheKey) && Intrinsics.m123810e(this.headers, c57182m.headers) && Intrinsics.m123810e(this.tags, c57182m.tags) && Intrinsics.m123810e(this.parameters, c57182m.parameters) && this.memoryCachePolicy == c57182m.memoryCachePolicy && this.diskCachePolicy == c57182m.diskCachePolicy && this.networkCachePolicy == c57182m.networkCachePolicy;
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final Bitmap.Config getConfig() {
        return this.config;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final Context getContext() {
        return this.context;
    }

    /* renamed from: h, reason: from getter */
    public final String getDiskCacheKey() {
        return this.diskCacheKey;
    }

    public int hashCode() {
        int iHashCode = ((this.context.hashCode() * 31) + this.config.hashCode()) * 31;
        ColorSpace colorSpace = this.colorSpace;
        int iHashCode2 = (((((((((((iHashCode + (colorSpace != null ? colorSpace.hashCode() : 0)) * 31) + this.size.hashCode()) * 31) + this.scale.hashCode()) * 31) + Boolean.hashCode(this.allowInexactSize)) * 31) + Boolean.hashCode(this.allowRgb565)) * 31) + Boolean.hashCode(this.premultipliedAlpha)) * 31;
        String str = this.diskCacheKey;
        return ((((((((((((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31) + this.headers.hashCode()) * 31) + this.tags.hashCode()) * 31) + this.parameters.hashCode()) * 31) + this.memoryCachePolicy.hashCode()) * 31) + this.diskCachePolicy.hashCode()) * 31) + this.networkCachePolicy.hashCode();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final EnumC57171b getDiskCachePolicy() {
        return this.diskCachePolicy;
    }

    @NotNull
    /* renamed from: j, reason: from getter */
    public final Headers getHeaders() {
        return this.headers;
    }

    @NotNull
    /* renamed from: k, reason: from getter */
    public final EnumC57171b getNetworkCachePolicy() {
        return this.networkCachePolicy;
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final Parameters getParameters() {
        return this.parameters;
    }

    /* renamed from: m, reason: from getter */
    public final boolean getPremultipliedAlpha() {
        return this.premultipliedAlpha;
    }

    @NotNull
    /* renamed from: n, reason: from getter */
    public final EnumC59715h getScale() {
        return this.scale;
    }

    @NotNull
    /* renamed from: o, reason: from getter */
    public final Size getSize() {
        return this.size;
    }

    @NotNull
    /* renamed from: p, reason: from getter */
    public final Tags getTags() {
        return this.tags;
    }
}
