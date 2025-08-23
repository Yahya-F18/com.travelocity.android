package zw2;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: MarkerGenerator.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\t\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\n¨\u0006\u000b"}, m122960d2 = {"Lzw2/b1;", "", "", "qualifier", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "e", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zw2.b1 */
/* loaded from: classes2.dex */
public final class EnumC88776b1 {

    /* renamed from: e */
    public static final EnumC88776b1 f367143e = new EnumC88776b1("PRICE_ICON_MARKER", 0, "price_icon_marker");

    /* renamed from: f */
    public static final /* synthetic */ EnumC88776b1[] f367144f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f367145g;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String qualifier;

    static {
        EnumC88776b1[] enumC88776b1ArrM279005a = m279005a();
        f367144f = enumC88776b1ArrM279005a;
        f367145g = EnumEntriesKt.m123683a(enumC88776b1ArrM279005a);
    }

    public EnumC88776b1(String str, int i14, String str2) {
        this.qualifier = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC88776b1[] m279005a() {
        return new EnumC88776b1[]{f367143e};
    }

    public static EnumC88776b1 valueOf(String str) {
        return (EnumC88776b1) Enum.valueOf(EnumC88776b1.class, str);
    }

    public static EnumC88776b1[] values() {
        return (EnumC88776b1[]) f367144f.clone();
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getQualifier() {
        return this.qualifier;
    }
}
