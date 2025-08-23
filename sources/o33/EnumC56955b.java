package o33;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.C41405k;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: EGIconToggle.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m122960d2 = {"Lo33/b;", "", "<init>", "(Ljava/lang/String;I)V", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", PhoneLaunchActivity.TAG, "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: o33.b */
/* loaded from: classes3.dex */
public final class EnumC56955b {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: e */
    public static final EnumC56955b f225612e = new EnumC56955b("ENABLED", 0);

    /* renamed from: f */
    public static final EnumC56955b f225613f = new EnumC56955b(Constants.AMENITY_STATE_DISABLED, 1);

    /* renamed from: g */
    public static final /* synthetic */ EnumC56955b[] f225614g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f225615h;

    /* compiled from: EGIconToggle.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lo33/b$a;", "", "<init>", "()V", "", "value", "Lo33/b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lo33/b;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: o33.b$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final EnumC56955b m177587a(@NotNull String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            if (C41405k.m130398A(value, "ENABLED", true)) {
                return EnumC56955b.f225612e;
            }
            if (C41405k.m130398A(value, Constants.AMENITY_STATE_DISABLED, true)) {
                return EnumC56955b.f225613f;
            }
            return null;
        }

        public Companion() {
        }
    }

    static {
        EnumC56955b[] enumC56955bArrM177586a = m177586a();
        f225614g = enumC56955bArrM177586a;
        f225615h = EnumEntriesKt.m123683a(enumC56955bArrM177586a);
        INSTANCE = new Companion(null);
    }

    public EnumC56955b(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC56955b[] m177586a() {
        return new EnumC56955b[]{f225612e, f225613f};
    }

    public static EnumC56955b valueOf(String str) {
        return (EnumC56955b) Enum.valueOf(EnumC56955b.class, str);
    }

    public static EnumC56955b[] values() {
        return (EnumC56955b[]) f225614g.clone();
    }
}
