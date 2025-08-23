package xb3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.reviews.ReviewsScreenConstantsKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: EGDSButtonContentAlignment.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m122960d2 = {"Lxb3/c;", "", "<init>", "(Ljava/lang/String;I)V", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", PhoneLaunchActivity.TAG, "g", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: xb3.c */
/* loaded from: classes7.dex */
public final class EnumC82433c {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: e */
    public static final EnumC82433c f340223e = new EnumC82433c(ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE, 0);

    /* renamed from: f */
    public static final EnumC82433c f340224f = new EnumC82433c("LEADING", 1);

    /* renamed from: g */
    public static final EnumC82433c f340225g = new EnumC82433c("TRAILING", 2);

    /* renamed from: h */
    public static final /* synthetic */ EnumC82433c[] f340226h;

    /* renamed from: i */
    public static final /* synthetic */ EnumEntries f340227i;

    /* compiled from: EGDSButtonContentAlignment.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lxb3/c$a;", "", "<init>", "()V", "", "ordinal", "Lxb3/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)Lxb3/c;", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: xb3.c$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final EnumC82433c m260392a(int ordinal) {
            return ordinal != 1 ? ordinal != 2 ? EnumC82433c.f340223e : EnumC82433c.f340225g : EnumC82433c.f340224f;
        }

        public Companion() {
        }
    }

    static {
        EnumC82433c[] enumC82433cArrM260391a = m260391a();
        f340226h = enumC82433cArrM260391a;
        f340227i = EnumEntriesKt.m123683a(enumC82433cArrM260391a);
        INSTANCE = new Companion(null);
    }

    public EnumC82433c(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC82433c[] m260391a() {
        return new EnumC82433c[]{f340223e, f340224f, f340225g};
    }

    public static EnumC82433c valueOf(String str) {
        return (EnumC82433c) Enum.valueOf(EnumC82433c.class, str);
    }

    public static EnumC82433c[] values() {
        return (EnumC82433c[]) f340226h.clone();
    }
}
