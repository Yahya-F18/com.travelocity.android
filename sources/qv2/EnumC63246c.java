package qv2;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: RideShareSummaryModels.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m122960d2 = {"Lqv2/c;", "", "<init>", "(Ljava/lang/String;I)V", "Lqv2/b;", "b", "()Lqv2/b;", "d", "e", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qv2.c */
/* loaded from: classes2.dex */
public final class EnumC63246c {

    /* renamed from: d */
    public static final EnumC63246c f252237d = new EnumC63246c("PICKUP", 0);

    /* renamed from: e */
    public static final EnumC63246c f252238e = new EnumC63246c("DROP_OFF", 1);

    /* renamed from: f */
    public static final /* synthetic */ EnumC63246c[] f252239f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f252240g;

    /* compiled from: RideShareSummaryModels.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qv2.c$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f252241a;

        static {
            int[] iArr = new int[EnumC63246c.values().length];
            try {
                iArr[EnumC63246c.f252237d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC63246c.f252238e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f252241a = iArr;
        }
    }

    static {
        EnumC63246c[] enumC63246cArrM196665a = m196665a();
        f252239f = enumC63246cArrM196665a;
        f252240g = EnumEntriesKt.m123683a(enumC63246cArrM196665a);
    }

    public EnumC63246c(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC63246c[] m196665a() {
        return new EnumC63246c[]{f252237d, f252238e};
    }

    public static EnumC63246c valueOf(String str) {
        return (EnumC63246c) Enum.valueOf(EnumC63246c.class, str);
    }

    public static EnumC63246c[] values() {
        return (EnumC63246c[]) f252239f.clone();
    }

    @NotNull
    /* renamed from: b */
    public final EnumC63245b m196666b() {
        int i14 = a.f252241a[ordinal()];
        if (i14 == 1) {
            return EnumC63245b.f252231e;
        }
        if (i14 == 2) {
            return EnumC63245b.f252232f;
        }
        throw new NoWhenBranchMatchedException();
    }
}
