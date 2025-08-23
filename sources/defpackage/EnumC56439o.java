package defpackage;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: HashingUtil.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, m122960d2 = {"Lo;", "", "", "algorithm", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "getAlgorithm", "()Ljava/lang/String;", "e", PhoneLaunchActivity.TAG, "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: o */
/* loaded from: classes18.dex */
public final class EnumC56439o {

    /* renamed from: e */
    public static final EnumC56439o f223670e = new EnumC56439o("SHA_256", 0, "SHA-256");

    /* renamed from: f */
    public static final EnumC56439o f223671f = new EnumC56439o("MD5", 1, "MD5");

    /* renamed from: g */
    public static final /* synthetic */ EnumC56439o[] f223672g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f223673h;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String algorithm;

    static {
        EnumC56439o[] enumC56439oArrM175777a = m175777a();
        f223672g = enumC56439oArrM175777a;
        f223673h = EnumEntriesKt.m123683a(enumC56439oArrM175777a);
    }

    public EnumC56439o(String str, int i14, String str2) {
        this.algorithm = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC56439o[] m175777a() {
        return new EnumC56439o[]{f223670e, f223671f};
    }

    public static EnumC56439o valueOf(String str) {
        return (EnumC56439o) Enum.valueOf(EnumC56439o.class, str);
    }

    public static EnumC56439o[] values() {
        return (EnumC56439o[]) f223672g.clone();
    }

    @NotNull
    public final String getAlgorithm() {
        return this.algorithm;
    }
}
