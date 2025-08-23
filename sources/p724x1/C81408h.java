package p724x1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: EmojiSupportMatch.android.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087@\u0018\u0000 \u00102\u00020\u0001:\u0001\u000eB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\u0005J\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0011"}, m122960d2 = {"Lx1/h;", "", "", "value", "e", "(I)I", "", "i", "(I)Ljava/lang/String;", "h", "other", "", PhoneLaunchActivity.TAG, "(ILjava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "b", "ui-text_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@JvmInline
/* renamed from: x1.h */
/* loaded from: classes.dex */
public final class C81408h {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: c */
    public static final int f336466c = m257596e(0);

    /* renamed from: d */
    public static final int f336467d = m257596e(1);

    /* renamed from: e */
    public static final int f336468e = m257596e(2);

    /* renamed from: a, reason: from kotlin metadata */
    public final int value;

    /* compiled from: EmojiSupportMatch.android.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0005\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001d\u0010\t\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u001d\u0010\u000b\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\r"}, m122960d2 = {"Lx1/h$a;", "", "<init>", "()V", "Lx1/h;", "Default", "I", "b", "()I", "None", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "All", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "ui-text_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: x1.h$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final int m257602a() {
            return C81408h.f336468e;
        }

        /* renamed from: b */
        public final int m257603b() {
            return C81408h.f336466c;
        }

        /* renamed from: c */
        public final int m257604c() {
            return C81408h.f336467d;
        }

        public Companion() {
        }
    }

    public /* synthetic */ C81408h(int i14) {
        this.value = i14;
    }

    /* renamed from: d */
    public static final /* synthetic */ C81408h m257595d(int i14) {
        return new C81408h(i14);
    }

    /* renamed from: f */
    public static boolean m257597f(int i14, Object obj) {
        return (obj instanceof C81408h) && i14 == ((C81408h) obj).getValue();
    }

    /* renamed from: g */
    public static final boolean m257598g(int i14, int i15) {
        return i14 == i15;
    }

    /* renamed from: h */
    public static int m257599h(int i14) {
        return Integer.hashCode(i14);
    }

    @NotNull
    /* renamed from: i */
    public static String m257600i(int i14) {
        if (i14 == f336466c) {
            return "EmojiSupportMatch.Default";
        }
        if (i14 == f336467d) {
            return "EmojiSupportMatch.None";
        }
        if (i14 == f336468e) {
            return "EmojiSupportMatch.All";
        }
        return "Invalid(value=" + i14 + ')';
    }

    public boolean equals(Object obj) {
        return m257597f(this.value, obj);
    }

    public int hashCode() {
        return m257599h(this.value);
    }

    /* renamed from: j, reason: from getter */
    public final /* synthetic */ int getValue() {
        return this.value;
    }

    @NotNull
    public String toString() {
        return m257600i(this.value);
    }

    /* renamed from: e */
    public static int m257596e(int i14) {
        return i14;
    }
}
