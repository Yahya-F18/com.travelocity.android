package jg2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: RoomGalleryAnalyticsConstant.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\r\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, m122960d2 = {"Ljg2/a;", "", "", "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jg2.a */
/* loaded from: classes19.dex */
public final class EnumC36603a {

    /* renamed from: e */
    public static final EnumC36603a f140501e = new EnumC36603a("PDP_MOSAIC", 0, "PDP_MOSAIC");

    /* renamed from: f */
    public static final EnumC36603a f140502f = new EnumC36603a("PDP_FULL_SCREEN_IMAGE_GALLERY", 1, "PDP_FULL_SCREEN_IMAGE_GALLERY");

    /* renamed from: g */
    public static final EnumC36603a f140503g = new EnumC36603a("PDP_FULL_IMAGE_GALLERY", 2, "PDP_FULL_IMAGE_GALLERY");

    /* renamed from: h */
    public static final EnumC36603a f140504h = new EnumC36603a("ROOMS_AND_RATES_SECTION", 3, "PDP_ROOMS_AND_RATES");

    /* renamed from: i */
    public static final EnumC36603a f140505i = new EnumC36603a("PDP_ROOM_DIALOG_INFO", 4, "PDP_ROOM_INFO");

    /* renamed from: j */
    public static final /* synthetic */ EnumC36603a[] f140506j;

    /* renamed from: k */
    public static final /* synthetic */ EnumEntries f140507k;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String value;

    static {
        EnumC36603a[] enumC36603aArrM109385a = m109385a();
        f140506j = enumC36603aArrM109385a;
        f140507k = EnumEntriesKt.m123683a(enumC36603aArrM109385a);
    }

    public EnumC36603a(String str, int i14, String str2) {
        this.value = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC36603a[] m109385a() {
        return new EnumC36603a[]{f140501e, f140502f, f140503g, f140504h, f140505i};
    }

    public static EnumC36603a valueOf(String str) {
        return (EnumC36603a) Enum.valueOf(EnumC36603a.class, str);
    }

    public static EnumC36603a[] values() {
        return (EnumC36603a[]) f140506j.clone();
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getValue() {
        return this.value;
    }
}
