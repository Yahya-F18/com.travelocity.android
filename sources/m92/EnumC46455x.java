package m92;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: InsurtechDialogTypeName.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\n¨\u0006\u000b"}, m122960d2 = {"Lm92/x;", "", "", "type", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "getType", "()Ljava/lang/String;", "e", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: m92.x */
/* loaded from: classes19.dex */
public final class EnumC46455x {

    /* renamed from: e */
    public static final EnumC46455x f186396e = new EnumC46455x("INSURTECH_LEARN_MORE_DIALOG_CONTENT", 0, "InsurtechLearnMoreDialogContent");

    /* renamed from: f */
    public static final /* synthetic */ EnumC46455x[] f186397f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f186398g;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String type;

    static {
        EnumC46455x[] enumC46455xArrM146328a = m146328a();
        f186397f = enumC46455xArrM146328a;
        f186398g = EnumEntriesKt.m123683a(enumC46455xArrM146328a);
    }

    public EnumC46455x(String str, int i14, String str2) {
        this.type = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC46455x[] m146328a() {
        return new EnumC46455x[]{f186396e};
    }

    public static EnumC46455x valueOf(String str) {
        return (EnumC46455x) Enum.valueOf(EnumC46455x.class, str);
    }

    public static EnumC46455x[] values() {
        return (EnumC46455x[]) f186397f.clone();
    }
}
