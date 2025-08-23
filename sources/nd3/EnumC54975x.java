package nd3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: EGDSToolBarAttributes.kt */
@Deprecated
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\r\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, m122960d2 = {"Lnd3/x;", "", "Lnd3/r;", "elevationType", "<init>", "(Ljava/lang/String;ILnd3/r;)V", "d", "Lnd3/r;", "b", "()Lnd3/r;", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: nd3.x */
/* loaded from: classes7.dex */
public final class EnumC54975x {

    /* renamed from: e */
    public static final EnumC54975x f217496e = new EnumC54975x("STANDARD", 0, EnumC54969r.f217464e);

    /* renamed from: f */
    public static final EnumC54975x f217497f = new EnumC54975x("STANDARD_FLOATING", 1, EnumC54969r.f217465f);

    /* renamed from: g */
    public static final EnumC54975x f217498g;

    /* renamed from: h */
    public static final EnumC54975x f217499h;

    /* renamed from: i */
    public static final EnumC54975x f217500i;

    /* renamed from: j */
    public static final /* synthetic */ EnumC54975x[] f217501j;

    /* renamed from: k */
    public static final /* synthetic */ EnumEntries f217502k;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final EnumC54969r elevationType;

    static {
        EnumC54969r enumC54969r = EnumC54969r.f217466g;
        f217498g = new EnumC54975x("STANDARD_FLAT", 2, enumC54969r);
        f217499h = new EnumC54975x("TRANSPARENT_ACTION", 3, enumC54969r);
        f217500i = new EnumC54975x("TRANSPARENT_ACTION_OVERLAY", 4, enumC54969r);
        EnumC54975x[] enumC54975xArrM171111a = m171111a();
        f217501j = enumC54975xArrM171111a;
        f217502k = EnumEntriesKt.m123683a(enumC54975xArrM171111a);
    }

    public EnumC54975x(String str, int i14, EnumC54969r enumC54969r) {
        this.elevationType = enumC54969r;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC54975x[] m171111a() {
        return new EnumC54975x[]{f217496e, f217497f, f217498g, f217499h, f217500i};
    }

    public static EnumC54975x valueOf(String str) {
        return (EnumC54975x) Enum.valueOf(EnumC54975x.class, str);
    }

    public static EnumC54975x[] values() {
        return (EnumC54975x[]) f217501j.clone();
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final EnumC54969r getElevationType() {
        return this.elevationType;
    }
}
