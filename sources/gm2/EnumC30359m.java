package gm2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ProductGalleryData.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, m122960d2 = {"Lgm2/m;", "", "", "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "e", PhoneLaunchActivity.TAG, "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gm2.m */
/* loaded from: classes2.dex */
public final class EnumC30359m {

    /* renamed from: e */
    public static final EnumC30359m f113609e = new EnumC30359m("COLUMN_VIEW", 0, "COLUMN_VIEW");

    /* renamed from: f */
    public static final EnumC30359m f113610f = new EnumC30359m("GRID_VIEW", 1, "GRID_VIEW");

    /* renamed from: g */
    public static final /* synthetic */ EnumC30359m[] f113611g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f113612h;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String value;

    static {
        EnumC30359m[] enumC30359mArrM90712a = m90712a();
        f113611g = enumC30359mArrM90712a;
        f113612h = EnumEntriesKt.m123683a(enumC30359mArrM90712a);
    }

    public EnumC30359m(String str, int i14, String str2) {
        this.value = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC30359m[] m90712a() {
        return new EnumC30359m[]{f113609e, f113610f};
    }

    public static EnumC30359m valueOf(String str) {
        return (EnumC30359m) Enum.valueOf(EnumC30359m.class, str);
    }

    public static EnumC30359m[] values() {
        return (EnumC30359m[]) f113611g.clone();
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getValue() {
        return this.value;
    }
}
