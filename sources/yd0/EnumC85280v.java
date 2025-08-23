package yd0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import ma.C46474g0;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: IconTheme.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, m122960d2 = {"Lyd0/v;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "getRawValue", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "l", "network_productionRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: yd0.v */
/* loaded from: classes17.dex */
public final class EnumC85280v {

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f351918f;

    /* renamed from: g */
    public static final EnumC85280v f351919g = new EnumC85280v("default", 0, "default");

    /* renamed from: h */
    public static final EnumC85280v f351920h = new EnumC85280v("emphasis", 1, "emphasis");

    /* renamed from: i */
    public static final EnumC85280v f351921i = new EnumC85280v("inverse", 2, "inverse");

    /* renamed from: j */
    public static final EnumC85280v f351922j = new EnumC85280v("negative", 3, "negative");

    /* renamed from: k */
    public static final EnumC85280v f351923k = new EnumC85280v("positive", 4, "positive");

    /* renamed from: l */
    public static final EnumC85280v f351924l = new EnumC85280v("UNKNOWN__", 5, "UNKNOWN__");

    /* renamed from: m */
    public static final /* synthetic */ EnumC85280v[] f351925m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f351926n;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    static {
        EnumC85280v[] enumC85280vArrM268051a = m268051a();
        f351925m = enumC85280vArrM268051a;
        f351926n = EnumEntriesKt.m123683a(enumC85280vArrM268051a);
        INSTANCE = new Companion(null);
        f351918f = new C46474g0("IconTheme", C41063f.m123530q("default", "emphasis", "inverse", "negative", "positive"));
    }

    public EnumC85280v(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC85280v[] m268051a() {
        return new EnumC85280v[]{f351919g, f351920h, f351921i, f351922j, f351923k, f351924l};
    }

    public static EnumC85280v valueOf(String str) {
        return (EnumC85280v) Enum.valueOf(EnumC85280v.class, str);
    }

    public static EnumC85280v[] values() {
        return (EnumC85280v[]) f351925m.clone();
    }
}
