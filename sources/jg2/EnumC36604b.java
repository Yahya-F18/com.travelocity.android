package jg2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: RoomGalleryAnalyticsConstant.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, m122960d2 = {"Ljg2/b;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jg2.b */
/* loaded from: classes19.dex */
public final class EnumC36604b {

    /* renamed from: d */
    public static final EnumC36604b f140509d = new EnumC36604b("LIST_IMPRESSION", 0);

    /* renamed from: e */
    public static final EnumC36604b f140510e = new EnumC36604b("THUMBNAIL_CLICK", 1);

    /* renamed from: f */
    public static final EnumC36604b f140511f = new EnumC36604b("GALLERY_LIST_IMPRESSION", 2);

    /* renamed from: g */
    public static final EnumC36604b f140512g = new EnumC36604b("GALLERY_FILTER_CLICK", 3);

    /* renamed from: h */
    public static final EnumC36604b f140513h = new EnumC36604b("GALLERY_LIST_TYPE_CHANGE", 4);

    /* renamed from: i */
    public static final EnumC36604b f140514i = new EnumC36604b("CHEVRON_ICON_CLICK", 5);

    /* renamed from: j */
    public static final EnumC36604b f140515j = new EnumC36604b("CAROUSEL_SWIPE", 6);

    /* renamed from: k */
    public static final EnumC36604b f140516k = new EnumC36604b("UNKNOWN", 7);

    /* renamed from: l */
    public static final /* synthetic */ EnumC36604b[] f140517l;

    /* renamed from: m */
    public static final /* synthetic */ EnumEntries f140518m;

    static {
        EnumC36604b[] enumC36604bArrM109387a = m109387a();
        f140517l = enumC36604bArrM109387a;
        f140518m = EnumEntriesKt.m123683a(enumC36604bArrM109387a);
    }

    public EnumC36604b(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC36604b[] m109387a() {
        return new EnumC36604b[]{f140509d, f140510e, f140511f, f140512g, f140513h, f140514i, f140515j, f140516k};
    }

    public static EnumC36604b valueOf(String str) {
        return (EnumC36604b) Enum.valueOf(EnumC36604b.class, str);
    }

    public static EnumC36604b[] values() {
        return (EnumC36604b[]) f140517l.clone();
    }
}
