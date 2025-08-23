package vx2;

import com.expedia.bookings.androidcommon.stories.StoriesConstants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: VacChatModels.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lvx2/w;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: vx2.w */
/* loaded from: classes2.dex */
public final class EnumC78542w {

    /* renamed from: d */
    public static final EnumC78542w f321804d = new EnumC78542w(StoriesConstants.CLOSE_BUTTON, 0);

    /* renamed from: e */
    public static final EnumC78542w f321805e = new EnumC78542w("MENU_BUTTON", 1);

    /* renamed from: f */
    public static final /* synthetic */ EnumC78542w[] f321806f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f321807g;

    static {
        EnumC78542w[] enumC78542wArrM246626a = m246626a();
        f321806f = enumC78542wArrM246626a;
        f321807g = EnumEntriesKt.m123683a(enumC78542wArrM246626a);
    }

    public EnumC78542w(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC78542w[] m246626a() {
        return new EnumC78542w[]{f321804d, f321805e};
    }

    public static EnumC78542w valueOf(String str) {
        return (EnumC78542w) Enum.valueOf(EnumC78542w.class, str);
    }

    public static EnumC78542w[] values() {
        return (EnumC78542w[]) f321806f.clone();
    }
}
