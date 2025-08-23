package ly1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.uq4;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: OnDestinationLinkClickListener.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m122960d2 = {"Lly1/c;", "", "<init>", "(Ljava/lang/String;I)V", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", PhoneLaunchActivity.TAG, "destination_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ly1.c */
/* loaded from: classes18.dex */
public final class EnumC45615c {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: e */
    public static final EnumC45615c f183200e = new EnumC45615c("EXTERNAL", 0);

    /* renamed from: f */
    public static final EnumC45615c f183201f = new EnumC45615c("INTERNAL", 1);

    /* renamed from: g */
    public static final /* synthetic */ EnumC45615c[] f183202g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f183203h;

    /* compiled from: OnDestinationLinkClickListener.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lly1/c$a;", "", "<init>", "()V", "Lmd0/uq4;", "target", "Lly1/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lmd0/uq4;)Lly1/c;", "destination_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ly1.c$a, reason: from kotlin metadata */
    public static final class Companion {

        /* compiled from: OnDestinationLinkClickListener.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: ly1.c$a$a, reason: collision with other inner class name */
        public /* synthetic */ class C89946a {

            /* renamed from: a */
            public static final /* synthetic */ int[] f183204a;

            static {
                int[] iArr = new int[uq4.values().length];
                try {
                    iArr[uq4.f202406g.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[uq4.f202408i.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[uq4.f202407h.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f183204a = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final EnumC45615c m143614a(@NotNull uq4 target) {
            Intrinsics.checkNotNullParameter(target, "target");
            int i14 = C89946a.f183204a[target.ordinal()];
            if (i14 == 1 || i14 == 2) {
                return EnumC45615c.f183200e;
            }
            if (i14 == 3) {
                return EnumC45615c.f183201f;
            }
            throw new NoWhenBranchMatchedException();
        }

        public Companion() {
        }
    }

    static {
        EnumC45615c[] enumC45615cArrM143613a = m143613a();
        f183202g = enumC45615cArrM143613a;
        f183203h = EnumEntriesKt.m123683a(enumC45615cArrM143613a);
        INSTANCE = new Companion(null);
    }

    public EnumC45615c(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC45615c[] m143613a() {
        return new EnumC45615c[]{f183200e, f183201f};
    }

    public static EnumC45615c valueOf(String str) {
        return (EnumC45615c) Enum.valueOf(EnumC45615c.class, str);
    }

    public static EnumC45615c[] values() {
        return (EnumC45615c[]) f183202g.clone();
    }
}
