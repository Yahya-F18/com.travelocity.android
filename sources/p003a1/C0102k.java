package p003a1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: ContentDataType.android.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0081@\u0018\u0000 \u00042\u00020\u0001:\u0001\u000eB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\u0005J\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0012"}, m122960d2 = {"La1/k;", "", "", "dataType", "b", "(I)I", "", "e", "(I)Ljava/lang/String;", "d", "other", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(ILjava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "getDataType", "()I", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@JvmInline
/* renamed from: a1.k */
/* loaded from: classes.dex */
public final class C0102k {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: c */
    public static final int f452c = m294b(1);

    /* renamed from: d */
    public static final int f453d = m294b(3);

    /* renamed from: e */
    public static final int f454e = m294b(4);

    /* renamed from: f */
    public static final int f455f = m294b(2);

    /* renamed from: g */
    public static final int f456g = m294b(0);

    /* renamed from: a, reason: from kotlin metadata */
    public final int dataType;

    /* compiled from: ContentDataType.android.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0005\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\t"}, m122960d2 = {"La1/k$a;", "", "<init>", "()V", "La1/k;", "Text", "I", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()I", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: a1.k$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final int m299a() {
            return C0102k.f452c;
        }

        public Companion() {
        }
    }

    /* renamed from: c */
    public static boolean m295c(int i14, Object obj) {
        return (obj instanceof C0102k) && i14 == ((C0102k) obj).getDataType();
    }

    /* renamed from: d */
    public static int m296d(int i14) {
        return Integer.hashCode(i14);
    }

    /* renamed from: e */
    public static String m297e(int i14) {
        return "ContentDataType(dataType=" + i14 + ')';
    }

    public boolean equals(Object obj) {
        return m295c(this.dataType, obj);
    }

    /* renamed from: f, reason: from getter */
    public final /* synthetic */ int getDataType() {
        return this.dataType;
    }

    public int hashCode() {
        return m296d(this.dataType);
    }

    public String toString() {
        return m297e(this.dataType);
    }

    /* renamed from: b */
    public static int m294b(int i14) {
        return i14;
    }
}
