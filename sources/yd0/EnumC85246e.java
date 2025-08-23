package yd0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.C46474g0;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: AuthenticationState.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\bj\u0002\b\u000e¨\u0006\u000f"}, m122960d2 = {"Lyd0/e;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "j", "network_productionRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: yd0.e */
/* loaded from: classes17.dex */
public final class EnumC85246e {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f351754f;

    /* renamed from: g */
    public static final EnumC85246e f351755g = new EnumC85246e("ANONYMOUS", 0, "ANONYMOUS");

    /* renamed from: h */
    public static final EnumC85246e f351756h = new EnumC85246e("AUTHENTICATED", 1, "AUTHENTICATED");

    /* renamed from: i */
    public static final EnumC85246e f351757i = new EnumC85246e("IDENTIFIED", 2, "IDENTIFIED");

    /* renamed from: j */
    public static final EnumC85246e f351758j = new EnumC85246e("UNKNOWN__", 3, "UNKNOWN__");

    /* renamed from: k */
    public static final /* synthetic */ EnumC85246e[] f351759k;

    /* renamed from: l */
    public static final /* synthetic */ EnumEntries f351760l;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: AuthenticationState.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lyd0/e$a;", "", "<init>", "()V", "", "rawValue", "Lyd0/e;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lyd0/e;", "network_productionRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: yd0.e$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final EnumC85246e m267956a(@NotNull String rawValue) {
            EnumC85246e next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<EnumC85246e> it = EnumC85246e.m267954b().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (Intrinsics.m123810e(next.getRawValue(), rawValue)) {
                    break;
                }
            }
            EnumC85246e enumC85246e = next;
            return enumC85246e == null ? EnumC85246e.f351758j : enumC85246e;
        }

        public Companion() {
        }
    }

    static {
        EnumC85246e[] enumC85246eArrM267953a = m267953a();
        f351759k = enumC85246eArrM267953a;
        f351760l = EnumEntriesKt.m123683a(enumC85246eArrM267953a);
        INSTANCE = new Companion(null);
        f351754f = new C46474g0("AuthenticationState", C41063f.m123530q("ANONYMOUS", "AUTHENTICATED", "IDENTIFIED"));
    }

    public EnumC85246e(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC85246e[] m267953a() {
        return new EnumC85246e[]{f351755g, f351756h, f351757i, f351758j};
    }

    @NotNull
    /* renamed from: b */
    public static EnumEntries<EnumC85246e> m267954b() {
        return f351760l;
    }

    public static EnumC85246e valueOf(String str) {
        return (EnumC85246e) Enum.valueOf(EnumC85246e.class, str);
    }

    public static EnumC85246e[] values() {
        return (EnumC85246e[]) f351759k.clone();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
