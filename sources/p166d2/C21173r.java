package p166d2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.utils.ShoppingGraphqlBatchingKeys;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: ImeAction.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087@\u0018\u0000 \u00102\u00020\u0001:\u0001\u000eB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\u0005J\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0011"}, m122960d2 = {"Ld2/r;", "", "", "value", "k", "(I)I", "", "o", "(I)Ljava/lang/String;", "n", "other", "", "l", "(ILjava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "b", "ui-text_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@JvmInline
/* renamed from: d2.r */
/* loaded from: classes.dex */
public final class C21173r {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: c */
    public static final int f72970c = m62146k(-1);

    /* renamed from: d */
    public static final int f72971d = m62146k(1);

    /* renamed from: e */
    public static final int f72972e = m62146k(0);

    /* renamed from: f */
    public static final int f72973f = m62146k(2);

    /* renamed from: g */
    public static final int f72974g = m62146k(3);

    /* renamed from: h */
    public static final int f72975h = m62146k(4);

    /* renamed from: i */
    public static final int f72976i = m62146k(5);

    /* renamed from: j */
    public static final int f72977j = m62146k(6);

    /* renamed from: k */
    public static final int f72978k = m62146k(7);

    /* renamed from: a, reason: from kotlin metadata */
    public final int value;

    /* compiled from: ImeAction.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001e\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R&\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\t\u0010\u0003\u001a\u0004\b\u0007\u0010\bR&\u0010\n\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\n\u0010\u0006\u0012\u0004\b\f\u0010\u0003\u001a\u0004\b\u000b\u0010\bR&\u0010\r\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\r\u0010\u0006\u0012\u0004\b\u000f\u0010\u0003\u001a\u0004\b\u000e\u0010\bR&\u0010\u0010\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u0010\u0010\u0006\u0012\u0004\b\u0012\u0010\u0003\u001a\u0004\b\u0011\u0010\bR&\u0010\u0013\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u0013\u0010\u0006\u0012\u0004\b\u0015\u0010\u0003\u001a\u0004\b\u0014\u0010\bR&\u0010\u0016\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u0016\u0010\u0006\u0012\u0004\b\u0018\u0010\u0003\u001a\u0004\b\u0017\u0010\bR&\u0010\u0019\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u0019\u0010\u0006\u0012\u0004\b\u001b\u0010\u0003\u001a\u0004\b\u001a\u0010\bR&\u0010\u001c\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u001c\u0010\u0006\u0012\u0004\b\u001e\u0010\u0003\u001a\u0004\b\u001d\u0010\bR&\u0010\u001f\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u001f\u0010\u0006\u0012\u0004\b!\u0010\u0003\u001a\u0004\b \u0010\b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\""}, m122960d2 = {"Ld2/r$a;", "", "<init>", "()V", "Ld2/r;", "Unspecified", "I", "i", "()I", "getUnspecified-eUduSuo$annotations", "Default", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "getDefault-eUduSuo$annotations", "None", "e", "getNone-eUduSuo$annotations", "Go", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getGo-eUduSuo$annotations", ShoppingGraphqlBatchingKeys.BATCHING_KEY_SEARCH, "g", "getSearch-eUduSuo$annotations", "Send", "h", "getSend-eUduSuo$annotations", "Previous", PhoneLaunchActivity.TAG, "getPrevious-eUduSuo$annotations", "Next", "d", "getNext-eUduSuo$annotations", "Done", "b", "getDone-eUduSuo$annotations", "ui-text_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: d2.r$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final int m62152a() {
            return C21173r.f72971d;
        }

        /* renamed from: b */
        public final int m62153b() {
            return C21173r.f72978k;
        }

        /* renamed from: c */
        public final int m62154c() {
            return C21173r.f72973f;
        }

        /* renamed from: d */
        public final int m62155d() {
            return C21173r.f72977j;
        }

        /* renamed from: e */
        public final int m62156e() {
            return C21173r.f72972e;
        }

        /* renamed from: f */
        public final int m62157f() {
            return C21173r.f72976i;
        }

        /* renamed from: g */
        public final int m62158g() {
            return C21173r.f72974g;
        }

        /* renamed from: h */
        public final int m62159h() {
            return C21173r.f72975h;
        }

        /* renamed from: i */
        public final int m62160i() {
            return C21173r.f72970c;
        }

        public Companion() {
        }
    }

    public /* synthetic */ C21173r(int i14) {
        this.value = i14;
    }

    /* renamed from: j */
    public static final /* synthetic */ C21173r m62145j(int i14) {
        return new C21173r(i14);
    }

    /* renamed from: l */
    public static boolean m62147l(int i14, Object obj) {
        return (obj instanceof C21173r) && i14 == ((C21173r) obj).getValue();
    }

    /* renamed from: m */
    public static final boolean m62148m(int i14, int i15) {
        return i14 == i15;
    }

    /* renamed from: n */
    public static int m62149n(int i14) {
        return Integer.hashCode(i14);
    }

    @NotNull
    /* renamed from: o */
    public static String m62150o(int i14) {
        return m62148m(i14, f72970c) ? "Unspecified" : m62148m(i14, f72972e) ? "None" : m62148m(i14, f72971d) ? "Default" : m62148m(i14, f72973f) ? "Go" : m62148m(i14, f72974g) ? ShoppingGraphqlBatchingKeys.BATCHING_KEY_SEARCH : m62148m(i14, f72975h) ? "Send" : m62148m(i14, f72976i) ? "Previous" : m62148m(i14, f72977j) ? "Next" : m62148m(i14, f72978k) ? "Done" : "Invalid";
    }

    public boolean equals(Object obj) {
        return m62147l(this.value, obj);
    }

    public int hashCode() {
        return m62149n(this.value);
    }

    /* renamed from: p, reason: from getter */
    public final /* synthetic */ int getValue() {
        return this.value;
    }

    @NotNull
    public String toString() {
        return m62150o(this.value);
    }

    /* renamed from: k */
    public static int m62146k(int i14) {
        return i14;
    }
}
