package gf3;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: EGDSTeamVideoCustom.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lgf3/v1;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "sponsored-content_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gf3.v1 */
/* loaded from: classes6.dex */
public final class EnumC29859v1 {

    /* renamed from: d */
    public static final EnumC29859v1 f111405d = new EnumC29859v1("VIDEO_SETTING_OPTIONS", 0);

    /* renamed from: e */
    public static final EnumC29859v1 f111406e = new EnumC29859v1("CLOSED_CAPTION_OPTIONS", 1);

    /* renamed from: f */
    public static final /* synthetic */ EnumC29859v1[] f111407f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f111408g;

    static {
        EnumC29859v1[] enumC29859v1ArrM89055a = m89055a();
        f111407f = enumC29859v1ArrM89055a;
        f111408g = EnumEntriesKt.m123683a(enumC29859v1ArrM89055a);
    }

    public EnumC29859v1(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC29859v1[] m89055a() {
        return new EnumC29859v1[]{f111405d, f111406e};
    }

    public static EnumC29859v1 valueOf(String str) {
        return (EnumC29859v1) Enum.valueOf(EnumC29859v1.class, str);
    }

    public static EnumC29859v1[] values() {
        return (EnumC29859v1[]) f111407f.clone();
    }
}
