package qs1;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import md0.o20;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ConversationModel.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m122960d2 = {"Lqs1/g;", "", "<init>", "(Ljava/lang/String;I)V", "Lmd0/o20;", "b", "()Lmd0/o20;", "d", "e", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qs1.g */
/* loaded from: classes18.dex */
public final class EnumC62998g {

    /* renamed from: d */
    public static final EnumC62998g f251344d = new EnumC62998g("SUPPLIER", 0);

    /* renamed from: e */
    public static final EnumC62998g f251345e = new EnumC62998g("GROUP_CHAT", 1);

    /* renamed from: f */
    public static final /* synthetic */ EnumC62998g[] f251346f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f251347g;

    /* compiled from: ConversationModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qs1.g$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f251348a;

        static {
            int[] iArr = new int[EnumC62998g.values().length];
            try {
                iArr[EnumC62998g.f251344d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC62998g.f251345e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f251348a = iArr;
        }
    }

    static {
        EnumC62998g[] enumC62998gArrM196081a = m196081a();
        f251346f = enumC62998gArrM196081a;
        f251347g = EnumEntriesKt.m123683a(enumC62998gArrM196081a);
    }

    public EnumC62998g(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC62998g[] m196081a() {
        return new EnumC62998g[]{f251344d, f251345e};
    }

    public static EnumC62998g valueOf(String str) {
        return (EnumC62998g) Enum.valueOf(EnumC62998g.class, str);
    }

    public static EnumC62998g[] values() {
        return (EnumC62998g[]) f251346f.clone();
    }

    @NotNull
    /* renamed from: b */
    public final o20 m196082b() {
        int i14 = a.f251348a[ordinal()];
        if (i14 == 1) {
            return o20.f196770g;
        }
        if (i14 == 2) {
            return o20.f196771h;
        }
        throw new NoWhenBranchMatchedException();
    }
}
