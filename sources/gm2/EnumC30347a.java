package gm2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ProductGalleryData.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lgm2/a;", "", "", "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "e", PhoneLaunchActivity.TAG, "g", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gm2.a */
/* loaded from: classes2.dex */
public final class EnumC30347a {

    /* renamed from: e */
    public static final EnumC30347a f113540e = new EnumC30347a("PDP_MOSAIC", 0, "PDP_MOSAIC");

    /* renamed from: f */
    public static final EnumC30347a f113541f = new EnumC30347a("PDP_FULL_SCREEN_IMAGE_GALLERY", 1, "PDP_FULL_SCREEN_IMAGE_GALLERY");

    /* renamed from: g */
    public static final EnumC30347a f113542g = new EnumC30347a("PDP_FULL_IMAGE_GALLERY", 2, "PDP_FULL_IMAGE_GALLERY");

    /* renamed from: h */
    public static final /* synthetic */ EnumC30347a[] f113543h;

    /* renamed from: i */
    public static final /* synthetic */ EnumEntries f113544i;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String value;

    static {
        EnumC30347a[] enumC30347aArrM90674a = m90674a();
        f113543h = enumC30347aArrM90674a;
        f113544i = EnumEntriesKt.m123683a(enumC30347aArrM90674a);
    }

    public EnumC30347a(String str, int i14, String str2) {
        this.value = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC30347a[] m90674a() {
        return new EnumC30347a[]{f113540e, f113541f, f113542g};
    }

    public static EnumC30347a valueOf(String str) {
        return (EnumC30347a) Enum.valueOf(EnumC30347a.class, str);
    }

    public static EnumC30347a[] values() {
        return (EnumC30347a[]) f113543h.clone();
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getValue() {
        return this.value;
    }
}
