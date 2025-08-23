package p421m1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;

/* compiled from: PointerEvent.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087@\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u0006J\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0018\u0010\u0004\u001a\u00060\u0002j\u0002`\u00038\u0000X\u0080\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010\u0088\u0001\u0004\u0092\u0001\u00060\u0002j\u0002`\u0003¨\u0006\u0011"}, m122960d2 = {"Lm1/h0;", "", "", "Landroidx/compose/ui/input/pointer/NativePointerKeyboardModifiers;", "packedValue", "b", "(I)I", "", "e", "(I)Ljava/lang/String;", "d", "other", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(ILjava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@JvmInline
/* renamed from: m1.h0 */
/* loaded from: classes.dex */
public final class C45859h0 {

    /* renamed from: a, reason: from kotlin metadata */
    public final int packedValue;

    public /* synthetic */ C45859h0(int i14) {
        this.packedValue = i14;
    }

    /* renamed from: a */
    public static final /* synthetic */ C45859h0 m144434a(int i14) {
        return new C45859h0(i14);
    }

    /* renamed from: c */
    public static boolean m144436c(int i14, Object obj) {
        return (obj instanceof C45859h0) && i14 == ((C45859h0) obj).getPackedValue();
    }

    /* renamed from: d */
    public static int m144437d(int i14) {
        return Integer.hashCode(i14);
    }

    /* renamed from: e */
    public static String m144438e(int i14) {
        return "PointerKeyboardModifiers(packedValue=" + i14 + ')';
    }

    public boolean equals(Object obj) {
        return m144436c(this.packedValue, obj);
    }

    /* renamed from: f, reason: from getter */
    public final /* synthetic */ int getPackedValue() {
        return this.packedValue;
    }

    public int hashCode() {
        return m144437d(this.packedValue);
    }

    public String toString() {
        return m144438e(this.packedValue);
    }

    /* renamed from: b */
    public static int m144435b(int i14) {
        return i14;
    }
}
