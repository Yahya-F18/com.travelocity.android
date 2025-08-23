package p339j8;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.math.BigInteger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: Version.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 \"2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001%B)\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\f\u001a\u0004\u0018\u00010\u000fH\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0014R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0019\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u001b\u0010\u0014R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u000bR\u001b\u0010$\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006&"}, m122960d2 = {"Lj8/k;", "", "", "major", "minor", "patch", "", "description", "<init>", "(IIILjava/lang/String;)V", "toString", "()Ljava/lang/String;", "other", "b", "(Lj8/k;)I", "", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "d", "I", "k", "e", "l", PhoneLaunchActivity.TAG, "m", "g", "Ljava/lang/String;", "getDescription", "Ljava/math/BigInteger;", "h", "Lkotlin/Lazy;", "i", "()Ljava/math/BigInteger;", "bigInteger", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "window_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: j8.k */
/* loaded from: classes12.dex */
public final class C36236k implements Comparable<C36236k> {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: j */
    @NotNull
    public static final C36236k f139042j = new C36236k(0, 0, 0, "");

    /* renamed from: k */
    @NotNull
    public static final C36236k f139043k = new C36236k(0, 1, 0, "");

    /* renamed from: l */
    @NotNull
    public static final C36236k f139044l;

    /* renamed from: m */
    @NotNull
    public static final C36236k f139045m;

    /* renamed from: d, reason: from kotlin metadata */
    public final int major;

    /* renamed from: e, reason: from kotlin metadata */
    public final int minor;

    /* renamed from: f, reason: from kotlin metadata */
    public final int patch;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final String description;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final Lazy bigInteger;

    /* compiled from: Version.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lj8/k$a;", "", "<init>", "()V", "", "versionString", "Lj8/k;", "b", "(Ljava/lang/String;)Lj8/k;", "VERSION_0_1", "Lj8/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lj8/k;", "VERSION_PATTERN_STRING", "Ljava/lang/String;", "window_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: j8.k$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C36236k m108376a() {
            return C36236k.f139043k;
        }

        @JvmStatic
        /* renamed from: b */
        public final C36236k m108377b(String versionString) throws NumberFormatException {
            String strGroup;
            if (versionString != null && !StringsKt.m130339n0(versionString)) {
                Matcher matcher = Pattern.compile("(\\d+)(?:\\.(\\d+))(?:\\.(\\d+))(?:-(.+))?").matcher(versionString);
                if (matcher.matches() && (strGroup = matcher.group(1)) != null) {
                    int i14 = Integer.parseInt(strGroup);
                    String strGroup2 = matcher.group(2);
                    if (strGroup2 != null) {
                        int i15 = Integer.parseInt(strGroup2);
                        String strGroup3 = matcher.group(3);
                        if (strGroup3 != null) {
                            int i16 = Integer.parseInt(strGroup3);
                            String description = matcher.group(4) != null ? matcher.group(4) : "";
                            Intrinsics.checkNotNullExpressionValue(description, "description");
                            return new C36236k(i14, i15, i16, description, null);
                        }
                    }
                }
            }
            return null;
        }

        public Companion() {
        }
    }

    /* compiled from: Version.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Ljava/math/BigInteger;", "kotlin.jvm.PlatformType", "g", "()Ljava/math/BigInteger;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: j8.k$b */
    public static final class b extends Lambda implements Function0<BigInteger> {
        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final BigInteger invoke() {
            return BigInteger.valueOf(C36236k.this.getMajor()).shiftLeft(32).or(BigInteger.valueOf(C36236k.this.getMinor())).shiftLeft(32).or(BigInteger.valueOf(C36236k.this.getPatch()));
        }
    }

    static {
        C36236k c36236k = new C36236k(1, 0, 0, "");
        f139044l = c36236k;
        f139045m = c36236k;
    }

    public /* synthetic */ C36236k(int i14, int i15, int i16, String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(i14, i15, i16, str);
    }

    @Override // java.lang.Comparable
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public int compareTo(@NotNull C36236k other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return m108372i().compareTo(other.m108372i());
    }

    public boolean equals(Object other) {
        if (!(other instanceof C36236k)) {
            return false;
        }
        C36236k c36236k = (C36236k) other;
        return this.major == c36236k.major && this.minor == c36236k.minor && this.patch == c36236k.patch;
    }

    public int hashCode() {
        return ((((527 + this.major) * 31) + this.minor) * 31) + this.patch;
    }

    /* renamed from: i */
    public final BigInteger m108372i() {
        Object value = this.bigInteger.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-bigInteger>(...)");
        return (BigInteger) value;
    }

    /* renamed from: k, reason: from getter */
    public final int getMajor() {
        return this.major;
    }

    /* renamed from: l, reason: from getter */
    public final int getMinor() {
        return this.minor;
    }

    /* renamed from: m, reason: from getter */
    public final int getPatch() {
        return this.patch;
    }

    @NotNull
    public String toString() {
        String str;
        if (StringsKt.m130339n0(this.description)) {
            str = "";
        } else {
            str = '-' + this.description;
        }
        return this.major + '.' + this.minor + '.' + this.patch + str;
    }

    public C36236k(int i14, int i15, int i16, String str) {
        this.major = i14;
        this.minor = i15;
        this.patch = i16;
        this.description = str;
        this.bigInteger = LazyKt__LazyJVMKt.m122956b(new b());
    }
}
