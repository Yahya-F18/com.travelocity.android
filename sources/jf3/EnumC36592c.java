package jf3;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: EGDSTeamInteractionAction.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Ljf3/c;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "sponsored-content_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jf3.c */
/* loaded from: classes6.dex */
public final class EnumC36592c {

    /* renamed from: d */
    public static final EnumC36592c f140383d = new EnumC36592c("USER_INITIATED", 0);

    /* renamed from: e */
    public static final EnumC36592c f140384e = new EnumC36592c("SYSTEM_INITIATED", 1);

    /* renamed from: f */
    public static final /* synthetic */ EnumC36592c[] f140385f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f140386g;

    static {
        EnumC36592c[] enumC36592cArrM109278a = m109278a();
        f140385f = enumC36592cArrM109278a;
        f140386g = EnumEntriesKt.m123683a(enumC36592cArrM109278a);
    }

    public EnumC36592c(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC36592c[] m109278a() {
        return new EnumC36592c[]{f140383d, f140384e};
    }

    public static EnumC36592c valueOf(String str) {
        return (EnumC36592c) Enum.valueOf(EnumC36592c.class, str);
    }

    public static EnumC36592c[] values() {
        return (EnumC36592c[]) f140385f.clone();
    }
}
