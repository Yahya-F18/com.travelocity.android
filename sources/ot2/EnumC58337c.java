package ot2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TabElement;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: TripsLocationPermissionChecker.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lot2/c;", "", "", TabElement.JSON_PROPERTY_DISPLAY_NAME, "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "e", PhoneLaunchActivity.TAG, "g", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ot2.c */
/* loaded from: classes2.dex */
public final class EnumC58337c {

    /* renamed from: e */
    public static final EnumC58337c f232164e = new EnumC58337c("DONT_ALLOW", 0, "Don't allow");

    /* renamed from: f */
    public static final EnumC58337c f232165f = new EnumC58337c("WHILE_USING", 1, "Allow once");

    /* renamed from: g */
    public static final EnumC58337c f232166g = new EnumC58337c("ALWAYS_ALLOW", 2, "Always allow");

    /* renamed from: h */
    public static final /* synthetic */ EnumC58337c[] f232167h;

    /* renamed from: i */
    public static final /* synthetic */ EnumEntries f232168i;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String displayName;

    static {
        EnumC58337c[] enumC58337cArrM182573a = m182573a();
        f232167h = enumC58337cArrM182573a;
        f232168i = EnumEntriesKt.m123683a(enumC58337cArrM182573a);
    }

    public EnumC58337c(String str, int i14, String str2) {
        this.displayName = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC58337c[] m182573a() {
        return new EnumC58337c[]{f232164e, f232165f, f232166g};
    }

    public static EnumC58337c valueOf(String str) {
        return (EnumC58337c) Enum.valueOf(EnumC58337c.class, str);
    }

    public static EnumC58337c[] values() {
        return (EnumC58337c[]) f232167h.clone();
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getDisplayName() {
        return this.displayName;
    }
}
