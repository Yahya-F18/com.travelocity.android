package iu2;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ImageGalleryViewModel.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Liu2/d;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: iu2.d */
/* loaded from: classes2.dex */
public final class EnumC35595d {

    /* renamed from: d */
    public static final EnumC35595d f136089d = new EnumC35595d("IMAGE", 0);

    /* renamed from: e */
    public static final EnumC35595d f136090e = new EnumC35595d("VIDEO", 1);

    /* renamed from: f */
    public static final /* synthetic */ EnumC35595d[] f136091f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f136092g;

    static {
        EnumC35595d[] enumC35595dArrM106314a = m106314a();
        f136091f = enumC35595dArrM106314a;
        f136092g = EnumEntriesKt.m123683a(enumC35595dArrM106314a);
    }

    public EnumC35595d(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC35595d[] m106314a() {
        return new EnumC35595d[]{f136089d, f136090e};
    }

    public static EnumC35595d valueOf(String str) {
        return (EnumC35595d) Enum.valueOf(EnumC35595d.class, str);
    }

    public static EnumC35595d[] values() {
        return (EnumC35595d[]) f136091f.clone();
    }
}
