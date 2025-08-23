package qs1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import md0.f30;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: NotificationModel.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\u0007\u001a\u00020\u0000¢\u0006\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lqs1/y;", "", "<init>", "(Ljava/lang/String;I)V", "Lmd0/f30;", "i", "()Lmd0/f30;", "b", "()Lqs1/y;", "d", "e", PhoneLaunchActivity.TAG, "g", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qs1.y */
/* loaded from: classes18.dex */
public final class EnumC63016y {

    /* renamed from: d */
    public static final EnumC63016y f251421d = new EnumC63016y("READ", 0);

    /* renamed from: e */
    public static final EnumC63016y f251422e = new EnumC63016y("UNSEEN", 1);

    /* renamed from: f */
    public static final EnumC63016y f251423f = new EnumC63016y("SEEN", 2);

    /* renamed from: g */
    public static final EnumC63016y f251424g = new EnumC63016y("UNKNOWN", 3);

    /* renamed from: h */
    public static final /* synthetic */ EnumC63016y[] f251425h;

    /* renamed from: i */
    public static final /* synthetic */ EnumEntries f251426i;

    /* compiled from: NotificationModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qs1.y$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f251427a;

        static {
            int[] iArr = new int[EnumC63016y.values().length];
            try {
                iArr[EnumC63016y.f251421d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC63016y.f251422e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC63016y.f251423f.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC63016y.f251424g.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f251427a = iArr;
        }
    }

    static {
        EnumC63016y[] enumC63016yArrM196153a = m196153a();
        f251425h = enumC63016yArrM196153a;
        f251426i = EnumEntriesKt.m123683a(enumC63016yArrM196153a);
    }

    public EnumC63016y(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC63016y[] m196153a() {
        return new EnumC63016y[]{f251421d, f251422e, f251423f, f251424g};
    }

    public static EnumC63016y valueOf(String str) {
        return (EnumC63016y) Enum.valueOf(EnumC63016y.class, str);
    }

    public static EnumC63016y[] values() {
        return (EnumC63016y[]) f251425h.clone();
    }

    @NotNull
    /* renamed from: b */
    public final EnumC63016y m196154b() {
        int i14 = a.f251427a[ordinal()];
        return i14 != 1 ? (i14 == 2 || i14 == 3) ? f251421d : f251424g : f251423f;
    }

    @NotNull
    /* renamed from: i */
    public final f30 m196155i() {
        int i14 = a.f251427a[ordinal()];
        if (i14 == 1) {
            return f30.f190817g;
        }
        if (i14 == 2) {
            return f30.f190820j;
        }
        if (i14 == 3) {
            return f30.f190818h;
        }
        if (i14 == 4) {
            return f30.f190819i;
        }
        throw new NoWhenBranchMatchedException();
    }
}
