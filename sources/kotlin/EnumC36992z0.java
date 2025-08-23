package kotlin;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: AffiliateCreatorToolbarState.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, m122960d2 = {"Ljj1/z0;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jj1.z0 */
/* loaded from: classes18.dex */
public final class EnumC36992z0 {

    /* renamed from: d */
    public static final EnumC36992z0 f141961d = new EnumC36992z0("SHOW_TOOLBOX_COACH_MARK", 0);

    /* renamed from: e */
    public static final EnumC36992z0 f141962e = new EnumC36992z0("SHOW_LINK_COACH_MARK", 1);

    /* renamed from: f */
    public static final EnumC36992z0 f141963f = new EnumC36992z0("SHOW_STATS_COACH_MARK", 2);

    /* renamed from: g */
    public static final EnumC36992z0 f141964g = new EnumC36992z0("SHOW_UPLOAD_VIDEO_COACH_MARK", 3);

    /* renamed from: h */
    public static final EnumC36992z0 f141965h = new EnumC36992z0("SHOW_ADD_COLLECTION_COACH_MARK", 4);

    /* renamed from: i */
    public static final EnumC36992z0 f141966i = new EnumC36992z0("EXPANDED", 5);

    /* renamed from: j */
    public static final EnumC36992z0 f141967j = new EnumC36992z0("COLLAPSED", 6);

    /* renamed from: k */
    public static final /* synthetic */ EnumC36992z0[] f141968k;

    /* renamed from: l */
    public static final /* synthetic */ EnumEntries f141969l;

    static {
        EnumC36992z0[] enumC36992z0ArrM110483a = m110483a();
        f141968k = enumC36992z0ArrM110483a;
        f141969l = EnumEntriesKt.m123683a(enumC36992z0ArrM110483a);
    }

    public EnumC36992z0(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC36992z0[] m110483a() {
        return new EnumC36992z0[]{f141961d, f141962e, f141963f, f141964g, f141965h, f141966i, f141967j};
    }

    public static EnumC36992z0 valueOf(String str) {
        return (EnumC36992z0) Enum.valueOf(EnumC36992z0.class, str);
    }

    public static EnumC36992z0[] values() {
        return (EnumC36992z0[]) f141968k.clone();
    }
}
