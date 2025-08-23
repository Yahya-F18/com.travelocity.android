package sb3;

import com.expedia.account.signin.viewmodel.MFADialogViewModel;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: EGDSTextInputType.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, m122960d2 = {"Lsb3/p;", "", "<init>", "(Ljava/lang/String;I)V", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "m", "n", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: sb3.p */
/* loaded from: classes7.dex */
public final class EnumC68191p {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: e */
    public static final EnumC68191p f272817e = new EnumC68191p("STANDARD", 0);

    /* renamed from: f */
    public static final EnumC68191p f272818f = new EnumC68191p("INFO", 1);

    /* renamed from: g */
    public static final EnumC68191p f272819g = new EnumC68191p("CLEAR", 2);

    /* renamed from: h */
    public static final EnumC68191p f272820h = new EnumC68191p(MFADialogViewModel.PASSWORD, 3);

    /* renamed from: i */
    public static final EnumC68191p f272821i = new EnumC68191p("PAYMENT", 4);

    /* renamed from: j */
    public static final EnumC68191p f272822j = new EnumC68191p("PHONE", 5);

    /* renamed from: k */
    public static final EnumC68191p f272823k = new EnumC68191p("NUMBER", 6);

    /* renamed from: l */
    public static final EnumC68191p f272824l = new EnumC68191p("SELECT", 7);

    /* renamed from: m */
    public static final EnumC68191p f272825m = new EnumC68191p("FAKE", 8);

    /* renamed from: n */
    public static final EnumC68191p f272826n = new EnumC68191p(MFADialogViewModel.EMAIL, 9);

    /* renamed from: o */
    public static final /* synthetic */ EnumC68191p[] f272827o;

    /* renamed from: p */
    public static final /* synthetic */ EnumEntries f272828p;

    /* compiled from: EGDSTextInputType.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lsb3/p$a;", "", "<init>", "()V", "", "ordinal", "Lsb3/p;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)Lsb3/p;", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: sb3.p$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final EnumC68191p m213983a(int ordinal) {
            switch (ordinal) {
                case 1:
                    return EnumC68191p.f272818f;
                case 2:
                    return EnumC68191p.f272819g;
                case 3:
                    return EnumC68191p.f272820h;
                case 4:
                    return EnumC68191p.f272821i;
                case 5:
                    return EnumC68191p.f272822j;
                case 6:
                    return EnumC68191p.f272823k;
                case 7:
                    return EnumC68191p.f272824l;
                case 8:
                    return EnumC68191p.f272825m;
                case 9:
                    return EnumC68191p.f272826n;
                default:
                    return EnumC68191p.f272817e;
            }
        }

        public Companion() {
        }
    }

    static {
        EnumC68191p[] enumC68191pArrM213982a = m213982a();
        f272827o = enumC68191pArrM213982a;
        f272828p = EnumEntriesKt.m123683a(enumC68191pArrM213982a);
        INSTANCE = new Companion(null);
    }

    public EnumC68191p(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC68191p[] m213982a() {
        return new EnumC68191p[]{f272817e, f272818f, f272819g, f272820h, f272821i, f272822j, f272823k, f272824l, f272825m, f272826n};
    }

    public static EnumC68191p valueOf(String str) {
        return (EnumC68191p) Enum.valueOf(EnumC68191p.class, str);
    }

    public static EnumC68191p[] values() {
        return (EnumC68191p[]) f272827o.clone();
    }
}
