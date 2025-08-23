package r93;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.components.core.C18376R;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: EGDSTeamToolBarAttributes.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, m122960d2 = {"Lr93/d;", "", "", "elevation", "<init>", "(Ljava/lang/String;II)V", "d", "I", "b", "()I", "e", PhoneLaunchActivity.TAG, "app-shell_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: r93.d */
/* loaded from: classes7.dex */
public final class EnumC63902d {

    /* renamed from: e */
    public static final EnumC63902d f254808e = new EnumC63902d("FLOATING_ELEVATION", 0, C18376R.dimen.toolbar__floating__shadow_elevation);

    /* renamed from: f */
    public static final EnumC63902d f254809f = new EnumC63902d("NO_ELEVATION", 1, C18376R.dimen.elevation__0);

    /* renamed from: g */
    public static final /* synthetic */ EnumC63902d[] f254810g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f254811h;

    /* renamed from: d, reason: from kotlin metadata */
    public final int elevation;

    static {
        EnumC63902d[] enumC63902dArrM198746a = m198746a();
        f254810g = enumC63902dArrM198746a;
        f254811h = EnumEntriesKt.m123683a(enumC63902dArrM198746a);
    }

    public EnumC63902d(String str, int i14, int i15) {
        this.elevation = i15;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC63902d[] m198746a() {
        return new EnumC63902d[]{f254808e, f254809f};
    }

    public static EnumC63902d valueOf(String str) {
        return (EnumC63902d) Enum.valueOf(EnumC63902d.class, str);
    }

    public static EnumC63902d[] values() {
        return (EnumC63902d[]) f254810g.clone();
    }

    /* renamed from: b, reason: from getter */
    public final int getElevation() {
        return this.elevation;
    }
}
