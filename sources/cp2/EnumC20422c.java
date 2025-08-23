package cp2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: DatePickerTab.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\f\b\u0080\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, m122960d2 = {"Lcp2/c;", "", "", "position", "<init>", "(Ljava/lang/String;II)V", "d", "I", "i", "()I", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PhoneLaunchActivity.TAG, "g", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: cp2.c */
/* loaded from: classes2.dex */
public final class EnumC20422c {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    public static final EnumC20422c f70164f = new EnumC20422c("CALENDAR", 0, 0);

    /* renamed from: g */
    public static final EnumC20422c f70165g = new EnumC20422c("FLEXIBLE_DATES", 1, 1);

    /* renamed from: h */
    public static final /* synthetic */ EnumC20422c[] f70166h;

    /* renamed from: i */
    public static final /* synthetic */ EnumEntries f70167i;

    /* renamed from: d, reason: from kotlin metadata */
    public final int position;

    /* compiled from: DatePickerTab.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lcp2/c$a;", "", "<init>", "()V", "Lcp2/g;", "flexibleDatesMode", "Lcp2/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcp2/g;)Lcp2/c;", "", "position", "b", "(I)Lcp2/c;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: cp2.c$a, reason: from kotlin metadata */
    public static final class Companion {

        /* compiled from: DatePickerTab.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: cp2.c$a$a, reason: collision with other inner class name */
        public /* synthetic */ class C89612a {

            /* renamed from: a */
            public static final /* synthetic */ int[] f70169a;

            static {
                int[] iArr = new int[EnumC20426g.values().length];
                try {
                    iArr[EnumC20426g.f70186d.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC20426g.f70187e.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f70169a = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final EnumC20422c m59363a(@NotNull EnumC20426g flexibleDatesMode) {
            Intrinsics.checkNotNullParameter(flexibleDatesMode, "flexibleDatesMode");
            int i14 = C89612a.f70169a[flexibleDatesMode.ordinal()];
            if (i14 == 1) {
                return EnumC20422c.f70164f;
            }
            if (i14 == 2) {
                return EnumC20422c.f70165g;
            }
            throw new NoWhenBranchMatchedException();
        }

        @NotNull
        /* renamed from: b */
        public final EnumC20422c m59364b(int position) {
            EnumC20422c next;
            Iterator<EnumC20422c> it = EnumC20422c.m59361b().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (next.getPosition() == position) {
                    break;
                }
            }
            EnumC20422c enumC20422c = next;
            return enumC20422c == null ? EnumC20422c.f70164f : enumC20422c;
        }

        public Companion() {
        }
    }

    static {
        EnumC20422c[] enumC20422cArrM59360a = m59360a();
        f70166h = enumC20422cArrM59360a;
        f70167i = EnumEntriesKt.m123683a(enumC20422cArrM59360a);
        INSTANCE = new Companion(null);
    }

    public EnumC20422c(String str, int i14, int i15) {
        this.position = i15;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC20422c[] m59360a() {
        return new EnumC20422c[]{f70164f, f70165g};
    }

    @NotNull
    /* renamed from: b */
    public static EnumEntries<EnumC20422c> m59361b() {
        return f70167i;
    }

    public static EnumC20422c valueOf(String str) {
        return (EnumC20422c) Enum.valueOf(EnumC20422c.class, str);
    }

    public static EnumC20422c[] values() {
        return (EnumC20422c[]) f70166h.clone();
    }

    /* renamed from: i, reason: from getter */
    public final int getPosition() {
        return this.position;
    }
}
