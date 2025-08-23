package yq1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: DynamicMapEvents.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lyq1/l0;", "", "", PillElement.JSON_PROPERTY_LABEL, "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "e", PhoneLaunchActivity.TAG, "g", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: yq1.l0 */
/* loaded from: classes18.dex */
public final class EnumC85932l0 {

    /* renamed from: e */
    public static final EnumC85932l0 f354386e = new EnumC85932l0("ZOOM_IN", 0, "zoom_in");

    /* renamed from: f */
    public static final EnumC85932l0 f354387f = new EnumC85932l0("ZOOM_OUT", 1, "zoom_out");

    /* renamed from: g */
    public static final EnumC85932l0 f354388g = new EnumC85932l0("PAN", 2, "pan");

    /* renamed from: h */
    public static final /* synthetic */ EnumC85932l0[] f354389h;

    /* renamed from: i */
    public static final /* synthetic */ EnumEntries f354390i;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String label;

    static {
        EnumC85932l0[] enumC85932l0ArrM269859a = m269859a();
        f354389h = enumC85932l0ArrM269859a;
        f354390i = EnumEntriesKt.m123683a(enumC85932l0ArrM269859a);
    }

    public EnumC85932l0(String str, int i14, String str2) {
        this.label = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC85932l0[] m269859a() {
        return new EnumC85932l0[]{f354386e, f354387f, f354388g};
    }

    public static EnumC85932l0 valueOf(String str) {
        return (EnumC85932l0) Enum.valueOf(EnumC85932l0.class, str);
    }

    public static EnumC85932l0[] values() {
        return (EnumC85932l0[]) f354389h.clone();
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getLabel() {
        return this.label;
    }
}
