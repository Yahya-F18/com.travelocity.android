package vx2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.performance.rum.utils.RumPerformanceTrackerConstants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ChatWebSocketBaseViewModel.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, m122960d2 = {"Lvx2/b0;", "", "", "event", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "e", PhoneLaunchActivity.TAG, "g", "h", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: vx2.b0 */
/* loaded from: classes2.dex */
public final class EnumC78504b0 {

    /* renamed from: e */
    public static final EnumC78504b0 f321620e = new EnumC78504b0("Participant", 0, "participant");

    /* renamed from: f */
    public static final EnumC78504b0 f321621f = new EnumC78504b0("TypingIndicator", 1, "typingIndicator");

    /* renamed from: g */
    public static final EnumC78504b0 f321622g = new EnumC78504b0(RumPerformanceTrackerConstants.EVENT, 2, "event");

    /* renamed from: h */
    public static final EnumC78504b0 f321623h = new EnumC78504b0("Conversation", 3, "conversation");

    /* renamed from: i */
    public static final /* synthetic */ EnumC78504b0[] f321624i;

    /* renamed from: j */
    public static final /* synthetic */ EnumEntries f321625j;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String event;

    static {
        EnumC78504b0[] enumC78504b0ArrM246450a = m246450a();
        f321624i = enumC78504b0ArrM246450a;
        f321625j = EnumEntriesKt.m123683a(enumC78504b0ArrM246450a);
    }

    public EnumC78504b0(String str, int i14, String str2) {
        this.event = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC78504b0[] m246450a() {
        return new EnumC78504b0[]{f321620e, f321621f, f321622g, f321623h};
    }

    public static EnumC78504b0 valueOf(String str) {
        return (EnumC78504b0) Enum.valueOf(EnumC78504b0.class, str);
    }

    public static EnumC78504b0[] values() {
        return (EnumC78504b0[]) f321624i.clone();
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getEvent() {
        return this.event;
    }
}
