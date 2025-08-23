package a12;

import com.expedia.bookings.growth.utils.ShareScreenshotImpl;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: Packages.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, m122960d2 = {"La12/b;", "", "", Constants.SERVICE_PACKAGES, "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "e", PhoneLaunchActivity.TAG, "eg-share-sheet_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: a12.b */
/* loaded from: classes19.dex */
public final class EnumC0108b {

    /* renamed from: e */
    public static final EnumC0108b f516e = new EnumC0108b("WHATSAPP", 0, "com.whatsapp");

    /* renamed from: f */
    public static final EnumC0108b f517f = new EnumC0108b("FACEBOOK_MESSENGER", 1, ShareScreenshotImpl.MESSENGER_PACKAGE_NAME);

    /* renamed from: g */
    public static final /* synthetic */ EnumC0108b[] f518g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f519h;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String packages;

    static {
        EnumC0108b[] enumC0108bArrM321a = m321a();
        f518g = enumC0108bArrM321a;
        f519h = EnumEntriesKt.m123683a(enumC0108bArrM321a);
    }

    public EnumC0108b(String str, int i14, String str2) {
        this.packages = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC0108b[] m321a() {
        return new EnumC0108b[]{f516e, f517f};
    }

    public static EnumC0108b valueOf(String str) {
        return (EnumC0108b) Enum.valueOf(EnumC0108b.class, str);
    }

    public static EnumC0108b[] values() {
        return (EnumC0108b[]) f518g.clone();
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getPackages() {
        return this.packages;
    }
}
