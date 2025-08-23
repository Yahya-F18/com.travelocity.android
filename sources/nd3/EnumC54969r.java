package nd3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.components.core.C18376R;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: EGDSToolBarAttributes.kt */
@Deprecated
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u000b\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lnd3/r;", "", "", "elevation", "<init>", "(Ljava/lang/String;II)V", "d", "I", "b", "()I", "e", PhoneLaunchActivity.TAG, "g", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: nd3.r */
/* loaded from: classes7.dex */
public final class EnumC54969r {

    /* renamed from: e */
    public static final EnumC54969r f217464e = new EnumC54969r("DEFAULT_ELEVATION", 0, C18376R.dimen.toolbar__default__shadow_elevation);

    /* renamed from: f */
    public static final EnumC54969r f217465f = new EnumC54969r("FLOATING_ELEVATION", 1, C18376R.dimen.toolbar__floating__shadow_elevation);

    /* renamed from: g */
    public static final EnumC54969r f217466g = new EnumC54969r("NO_ELEVATION", 2, C18376R.dimen.elevation__0);

    /* renamed from: h */
    public static final /* synthetic */ EnumC54969r[] f217467h;

    /* renamed from: i */
    public static final /* synthetic */ EnumEntries f217468i;

    /* renamed from: d, reason: from kotlin metadata */
    public final int elevation;

    static {
        EnumC54969r[] enumC54969rArrM171095a = m171095a();
        f217467h = enumC54969rArrM171095a;
        f217468i = EnumEntriesKt.m123683a(enumC54969rArrM171095a);
    }

    public EnumC54969r(String str, int i14, int i15) {
        this.elevation = i15;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC54969r[] m171095a() {
        return new EnumC54969r[]{f217464e, f217465f, f217466g};
    }

    public static EnumC54969r valueOf(String str) {
        return (EnumC54969r) Enum.valueOf(EnumC54969r.class, str);
    }

    public static EnumC54969r[] values() {
        return (EnumC54969r[]) f217467h.clone();
    }

    /* renamed from: b, reason: from getter */
    public final int getElevation() {
        return this.elevation;
    }
}
