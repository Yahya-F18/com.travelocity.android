package vx2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.reviews.ReviewsScreenConstantsKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: VacChatModels.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, m122960d2 = {"Lvx2/z;", "", "", "event", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "getEvent", "()Ljava/lang/String;", "e", PhoneLaunchActivity.TAG, "g", "h", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: vx2.z */
/* loaded from: classes2.dex */
public final class EnumC78545z {

    /* renamed from: e */
    public static final EnumC78545z f321812e = new EnumC78545z("None", 0, ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE);

    /* renamed from: f */
    public static final EnumC78545z f321813f = new EnumC78545z("Typing", 1, "TYPING");

    /* renamed from: g */
    public static final EnumC78545z f321814g = new EnumC78545z("Activity", 2, "ACTIVITY");

    /* renamed from: h */
    public static final EnumC78545z f321815h = new EnumC78545z("ClearAll", 3, "CLEARALL");

    /* renamed from: i */
    public static final /* synthetic */ EnumC78545z[] f321816i;

    /* renamed from: j */
    public static final /* synthetic */ EnumEntries f321817j;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String event;

    static {
        EnumC78545z[] enumC78545zArrM246630a = m246630a();
        f321816i = enumC78545zArrM246630a;
        f321817j = EnumEntriesKt.m123683a(enumC78545zArrM246630a);
    }

    public EnumC78545z(String str, int i14, String str2) {
        this.event = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC78545z[] m246630a() {
        return new EnumC78545z[]{f321812e, f321813f, f321814g, f321815h};
    }

    public static EnumC78545z valueOf(String str) {
        return (EnumC78545z) Enum.valueOf(EnumC78545z.class, str);
    }

    public static EnumC78545z[] values() {
        return (EnumC78545z[]) f321816i.clone();
    }
}
