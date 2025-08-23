package ro2;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: FlightFeaturesInput.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\n¨\u0006\u000b"}, m122960d2 = {"Lro2/b;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "e", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ro2.b */
/* loaded from: classes2.dex */
public final class EnumC65768b {

    /* renamed from: e */
    public static final EnumC65768b f264192e = new EnumC65768b("DISABLE_TRAVELERS_STEP_INPUTS", 0, "DISABLE_TRAVELERS_STEP_INPUTS");

    /* renamed from: f */
    public static final /* synthetic */ EnumC65768b[] f264193f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f264194g;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    static {
        EnumC65768b[] enumC65768bArrM206366a = m206366a();
        f264193f = enumC65768bArrM206366a;
        f264194g = EnumEntriesKt.m123683a(enumC65768bArrM206366a);
    }

    public EnumC65768b(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC65768b[] m206366a() {
        return new EnumC65768b[]{f264192e};
    }

    public static EnumC65768b valueOf(String str) {
        return (EnumC65768b) Enum.valueOf(EnumC65768b.class, str);
    }

    public static EnumC65768b[] values() {
        return (EnumC65768b[]) f264193f.clone();
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
