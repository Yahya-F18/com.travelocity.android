package kotlin.internal;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: Annotations.kt */
@SinceKotlin
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0081\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lkotlin/internal/RequireKotlinVersionKind;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "kotlin-stdlib"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* loaded from: classes11.dex */
public final class RequireKotlinVersionKind {

    /* renamed from: d */
    public static final RequireKotlinVersionKind f160185d = new RequireKotlinVersionKind("LANGUAGE_VERSION", 0);

    /* renamed from: e */
    public static final RequireKotlinVersionKind f160186e = new RequireKotlinVersionKind("COMPILER_VERSION", 1);

    /* renamed from: f */
    public static final RequireKotlinVersionKind f160187f = new RequireKotlinVersionKind("API_VERSION", 2);

    /* renamed from: g */
    public static final /* synthetic */ RequireKotlinVersionKind[] f160188g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f160189h;

    static {
        RequireKotlinVersionKind[] requireKotlinVersionKindArrM123693a = m123693a();
        f160188g = requireKotlinVersionKindArrM123693a;
        f160189h = EnumEntriesKt.m123683a(requireKotlinVersionKindArrM123693a);
    }

    public RequireKotlinVersionKind(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ RequireKotlinVersionKind[] m123693a() {
        return new RequireKotlinVersionKind[]{f160185d, f160186e, f160187f};
    }

    public static RequireKotlinVersionKind valueOf(String str) {
        return (RequireKotlinVersionKind) Enum.valueOf(RequireKotlinVersionKind.class, str);
    }

    public static RequireKotlinVersionKind[] values() {
        return (RequireKotlinVersionKind[]) f160188g.clone();
    }
}
