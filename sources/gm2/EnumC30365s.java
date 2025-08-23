package gm2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ProductGalleryData.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, m122960d2 = {"Lgm2/s;", "", "", "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gm2.s */
/* loaded from: classes2.dex */
public final class EnumC30365s {

    /* renamed from: e */
    public static final EnumC30365s f113627e = new EnumC30365s("VIDEO_PLAYED", 0, "Video_Played");

    /* renamed from: f */
    public static final EnumC30365s f113628f = new EnumC30365s("VIDEO_PAUSED", 1, "Video_Paused");

    /* renamed from: g */
    public static final EnumC30365s f113629g = new EnumC30365s("VIDEO_PRESENTED", 2, "Video_Presented");

    /* renamed from: h */
    public static final EnumC30365s f113630h = new EnumC30365s("VIDEO_SELECTED", 3, "Video_Selected");

    /* renamed from: i */
    public static final EnumC30365s f113631i = new EnumC30365s("VIDEO_FAILED", 4, "Video_failed");

    /* renamed from: j */
    public static final /* synthetic */ EnumC30365s[] f113632j;

    /* renamed from: k */
    public static final /* synthetic */ EnumEntries f113633k;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String value;

    static {
        EnumC30365s[] enumC30365sArrM90723a = m90723a();
        f113632j = enumC30365sArrM90723a;
        f113633k = EnumEntriesKt.m123683a(enumC30365sArrM90723a);
    }

    public EnumC30365s(String str, int i14, String str2) {
        this.value = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC30365s[] m90723a() {
        return new EnumC30365s[]{f113627e, f113628f, f113629g, f113630h, f113631i};
    }

    public static EnumC30365s valueOf(String str) {
        return (EnumC30365s) Enum.valueOf(EnumC30365s.class, str);
    }

    public static EnumC30365s[] values() {
        return (EnumC30365s[]) f113632j.clone();
    }
}
