package kotlin;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FontFamilyResolver.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0080\b\u0018\u00002\u00020\u0001B3\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u000b\u0010\fJI\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0001HÆ\u0001ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001d\u0010\u0007\u001a\u00020\u00068\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u001a\u0010 \u001a\u0004\b!\u0010\u0014R\u001d\u0010\t\u001a\u00020\b8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b!\u0010 \u001a\u0004\b\"\u0010\u0014R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00018\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006&"}, m122960d2 = {"Lc2/u0;", "", "Lc2/n;", "fontFamily", "Lc2/d0;", "fontWeight", "Lc2/y;", "fontStyle", "Lc2/z;", "fontSynthesis", "resourceLoaderCacheKey", "<init>", "(Lc2/n;Lc2/d0;IILjava/lang/Object;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lc2/n;Lc2/d0;IILjava/lang/Object;)Lc2/u0;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lc2/n;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lc2/n;", "b", "Lc2/d0;", PhoneLaunchActivity.TAG, "()Lc2/d0;", "I", "d", "e", "Ljava/lang/Object;", "getResourceLoaderCacheKey", "()Ljava/lang/Object;", "ui-text_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: c2.u0, reason: from toString */
/* loaded from: classes.dex */
public final /* data */ class TypefaceRequest {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final AbstractC7402n fontFamily;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final FontWeight fontWeight;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final int fontStyle;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final int fontSynthesis;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final Object resourceLoaderCacheKey;

    public /* synthetic */ TypefaceRequest(AbstractC7402n abstractC7402n, FontWeight fontWeight, int i14, int i15, Object obj, DefaultConstructorMarker defaultConstructorMarker) {
        this(abstractC7402n, fontWeight, i14, i15, obj);
    }

    /* renamed from: b */
    public static /* synthetic */ TypefaceRequest m31160b(TypefaceRequest typefaceRequest, AbstractC7402n abstractC7402n, FontWeight fontWeight, int i14, int i15, Object obj, int i16, Object obj2) {
        if ((i16 & 1) != 0) {
            abstractC7402n = typefaceRequest.fontFamily;
        }
        if ((i16 & 2) != 0) {
            fontWeight = typefaceRequest.fontWeight;
        }
        if ((i16 & 4) != 0) {
            i14 = typefaceRequest.fontStyle;
        }
        if ((i16 & 8) != 0) {
            i15 = typefaceRequest.fontSynthesis;
        }
        if ((i16 & 16) != 0) {
            obj = typefaceRequest.resourceLoaderCacheKey;
        }
        Object obj3 = obj;
        int i17 = i14;
        return typefaceRequest.m31161a(abstractC7402n, fontWeight, i17, i15, obj3);
    }

    @NotNull
    /* renamed from: a */
    public final TypefaceRequest m31161a(AbstractC7402n fontFamily, @NotNull FontWeight fontWeight, int fontStyle, int fontSynthesis, Object resourceLoaderCacheKey) {
        return new TypefaceRequest(fontFamily, fontWeight, fontStyle, fontSynthesis, resourceLoaderCacheKey, null);
    }

    /* renamed from: c, reason: from getter */
    public final AbstractC7402n getFontFamily() {
        return this.fontFamily;
    }

    /* renamed from: d, reason: from getter */
    public final int getFontStyle() {
        return this.fontStyle;
    }

    /* renamed from: e, reason: from getter */
    public final int getFontSynthesis() {
        return this.fontSynthesis;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TypefaceRequest)) {
            return false;
        }
        TypefaceRequest typefaceRequest = (TypefaceRequest) other;
        return Intrinsics.m123810e(this.fontFamily, typefaceRequest.fontFamily) && Intrinsics.m123810e(this.fontWeight, typefaceRequest.fontWeight) && C7423y.m31189f(this.fontStyle, typefaceRequest.fontStyle) && C7424z.m31202h(this.fontSynthesis, typefaceRequest.fontSynthesis) && Intrinsics.m123810e(this.resourceLoaderCacheKey, typefaceRequest.resourceLoaderCacheKey);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final FontWeight getFontWeight() {
        return this.fontWeight;
    }

    public int hashCode() {
        AbstractC7402n abstractC7402n = this.fontFamily;
        int iHashCode = (((((((abstractC7402n == null ? 0 : abstractC7402n.hashCode()) * 31) + this.fontWeight.getWeight()) * 31) + C7423y.m31190g(this.fontStyle)) * 31) + C7424z.m31203i(this.fontSynthesis)) * 31;
        Object obj = this.resourceLoaderCacheKey;
        return iHashCode + (obj != null ? obj.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TypefaceRequest(fontFamily=" + this.fontFamily + ", fontWeight=" + this.fontWeight + ", fontStyle=" + ((Object) C7423y.m31191h(this.fontStyle)) + ", fontSynthesis=" + ((Object) C7424z.m31206l(this.fontSynthesis)) + ", resourceLoaderCacheKey=" + this.resourceLoaderCacheKey + ')';
    }

    public TypefaceRequest(AbstractC7402n abstractC7402n, FontWeight fontWeight, int i14, int i15, Object obj) {
        this.fontFamily = abstractC7402n;
        this.fontWeight = fontWeight;
        this.fontStyle = i14;
        this.fontSynthesis = i15;
        this.resourceLoaderCacheKey = obj;
    }
}
