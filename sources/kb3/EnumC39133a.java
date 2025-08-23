package kb3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: EGDSTypographyFactory.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\bj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, m122960d2 = {"Lkb3/a;", "", "", "maxLines", "<init>", "(Ljava/lang/String;II)V", "d", "I", "i", "()I", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "j", "k", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: kb3.a */
/* loaded from: classes7.dex */
public final class EnumC39133a {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final EnumC39133a[] f151748f;

    /* renamed from: g */
    public static final EnumC39133a f151749g = new EnumC39133a("ONE", 0, 1);

    /* renamed from: h */
    public static final EnumC39133a f151750h = new EnumC39133a("TWO", 1, 2);

    /* renamed from: i */
    public static final EnumC39133a f151751i = new EnumC39133a("THREE", 2, 3);

    /* renamed from: j */
    public static final EnumC39133a f151752j = new EnumC39133a("FOUR", 3, 4);

    /* renamed from: k */
    public static final EnumC39133a f151753k = new EnumC39133a("WRAP", 4, Integer.MAX_VALUE);

    /* renamed from: l */
    public static final /* synthetic */ EnumC39133a[] f151754l;

    /* renamed from: m */
    public static final /* synthetic */ EnumEntries f151755m;

    /* renamed from: d, reason: from kotlin metadata */
    public final int maxLines;

    /* compiled from: EGDSTypographyFactory.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lkb3/a$a;", "", "<init>", "()V", "", "value", "Lkb3/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)Lkb3/a;", "", "VALUES", "[Lkb3/a;", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: kb3.a$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final EnumC39133a m116930a(int value) {
            for (EnumC39133a enumC39133a : EnumC39133a.f151748f) {
                if (enumC39133a.getMaxLines() == value) {
                    return enumC39133a;
                }
            }
            return null;
        }

        public Companion() {
        }
    }

    static {
        EnumC39133a[] enumC39133aArrM116927a = m116927a();
        f151754l = enumC39133aArrM116927a;
        f151755m = EnumEntriesKt.m123683a(enumC39133aArrM116927a);
        INSTANCE = new Companion(null);
        f151748f = values();
    }

    public EnumC39133a(String str, int i14, int i15) {
        this.maxLines = i15;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC39133a[] m116927a() {
        return new EnumC39133a[]{f151749g, f151750h, f151751i, f151752j, f151753k};
    }

    public static EnumC39133a valueOf(String str) {
        return (EnumC39133a) Enum.valueOf(EnumC39133a.class, str);
    }

    public static EnumC39133a[] values() {
        return (EnumC39133a[]) f151754l.clone();
    }

    /* renamed from: i, reason: from getter */
    public final int getMaxLines() {
        return this.maxLines;
    }
}
