package nh3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.google.android.libraries.places.api.model.PlaceTypes;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: SearchFormDeepLinkRouter.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m122960d2 = {"Lnh3/d;", "", "", PlaceTypes.ROUTE, "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "e", PhoneLaunchActivity.TAG, "search-entry_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: nh3.d */
/* loaded from: classes7.dex */
public final class EnumC55158d {

    /* renamed from: d */
    public static final EnumC55158d f218311d = new EnumC55158d("LODGING_SEARCH_FORM_SCREEN", 0, "LODGING_SEARCH_FORM_SCREEN");

    /* renamed from: e */
    public static final EnumC55158d f218312e = new EnumC55158d("CAR_SEARCH_FORM_SCREEN", 1, "CAR_SEARCH_FORM_SCREEN");

    /* renamed from: f */
    public static final EnumC55158d f218313f = new EnumC55158d("WEB_VIEW_FORM_SCREEN", 2, "WEB_VIEW_FORM_SCREEN");

    /* renamed from: g */
    public static final /* synthetic */ EnumC55158d[] f218314g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f218315h;

    static {
        EnumC55158d[] enumC55158dArrM171642a = m171642a();
        f218314g = enumC55158dArrM171642a;
        f218315h = EnumEntriesKt.m123683a(enumC55158dArrM171642a);
    }

    public EnumC55158d(String str, int i14, String str2) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC55158d[] m171642a() {
        return new EnumC55158d[]{f218311d, f218312e, f218313f};
    }

    public static EnumC55158d valueOf(String str) {
        return (EnumC55158d) Enum.valueOf(EnumC55158d.class, str);
    }

    public static EnumC55158d[] values() {
        return (EnumC55158d[]) f218314g.clone();
    }
}
