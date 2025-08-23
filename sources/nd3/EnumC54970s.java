package nd3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.components.core.C18376R;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: EGDSToolbarAttributesV2.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, m122960d2 = {"Lnd3/s;", "", "", "elevation", "<init>", "(Ljava/lang/String;II)V", "d", "I", "b", "()I", "e", PhoneLaunchActivity.TAG, "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: nd3.s */
/* loaded from: classes7.dex */
public final class EnumC54970s {

    /* renamed from: e */
    public static final EnumC54970s f217470e = new EnumC54970s("FLOATING_ELEVATION", 0, C18376R.dimen.toolbar__floating__shadow_elevation);

    /* renamed from: f */
    public static final EnumC54970s f217471f = new EnumC54970s("NO_ELEVATION", 1, C18376R.dimen.toolbar__default__shadow_elevation);

    /* renamed from: g */
    public static final /* synthetic */ EnumC54970s[] f217472g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f217473h;

    /* renamed from: d, reason: from kotlin metadata */
    public final int elevation;

    static {
        EnumC54970s[] enumC54970sArrM171097a = m171097a();
        f217472g = enumC54970sArrM171097a;
        f217473h = EnumEntriesKt.m123683a(enumC54970sArrM171097a);
    }

    public EnumC54970s(String str, int i14, int i15) {
        this.elevation = i15;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC54970s[] m171097a() {
        return new EnumC54970s[]{f217470e, f217471f};
    }

    public static EnumC54970s valueOf(String str) {
        return (EnumC54970s) Enum.valueOf(EnumC54970s.class, str);
    }

    public static EnumC54970s[] values() {
        return (EnumC54970s[]) f217472g.clone();
    }

    /* renamed from: b, reason: from getter */
    public final int getElevation() {
        return this.elevation;
    }
}
