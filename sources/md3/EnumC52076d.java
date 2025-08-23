package md3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextElement;
import kotlin.FontWeight;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: EGDSTextWeight.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lmd3/d;", "", "Lc2/d0;", TextElement.JSON_PROPERTY_WEIGHT, "<init>", "(Ljava/lang/String;ILc2/d0;)V", "d", "Lc2/d0;", "b", "()Lc2/d0;", "e", PhoneLaunchActivity.TAG, "g", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: md3.d */
/* loaded from: classes7.dex */
public final class EnumC52076d {

    /* renamed from: e */
    public static final EnumC52076d f208148e;

    /* renamed from: f */
    public static final EnumC52076d f208149f;

    /* renamed from: g */
    public static final EnumC52076d f208150g;

    /* renamed from: h */
    public static final /* synthetic */ EnumC52076d[] f208151h;

    /* renamed from: i */
    public static final /* synthetic */ EnumEntries f208152i;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final FontWeight weight;

    static {
        FontWeight.Companion companion = FontWeight.INSTANCE;
        f208148e = new EnumC52076d("NORMAL", 0, companion.m31078d());
        f208149f = new EnumC52076d("MEDIUM", 1, companion.m31077c());
        f208150g = new EnumC52076d("BOLD", 2, companion.m31075a());
        EnumC52076d[] enumC52076dArrM163787a = m163787a();
        f208151h = enumC52076dArrM163787a;
        f208152i = EnumEntriesKt.m123683a(enumC52076dArrM163787a);
    }

    public EnumC52076d(String str, int i14, FontWeight fontWeight) {
        this.weight = fontWeight;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC52076d[] m163787a() {
        return new EnumC52076d[]{f208148e, f208149f, f208150g};
    }

    public static EnumC52076d valueOf(String str) {
        return (EnumC52076d) Enum.valueOf(EnumC52076d.class, str);
    }

    public static EnumC52076d[] values() {
        return (EnumC52076d[]) f208151h.clone();
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final FontWeight getWeight() {
        return this.weight;
    }
}
