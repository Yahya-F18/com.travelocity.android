package pz2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.ranges.C41123b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: Experiment.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0004\u0010\u0007R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, m122960d2 = {"Lpz2/i;", "Lpz2/a;", "", "", "value", "<init>", "(Ljava/lang/String;II)V", "()I", "d", "I", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "shared-ui-core_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pz2.i */
/* loaded from: classes2.dex */
public final class EnumC61722i implements InterfaceC61714a {

    /* renamed from: e */
    @Deprecated
    public static final EnumC61722i f245438e = new EnumC61722i("UNDETERMINED", 0, -1);

    /* renamed from: f */
    public static final EnumC61722i f245439f = new EnumC61722i("CONTROL", 1, 0);

    /* renamed from: g */
    public static final EnumC61722i f245440g = new EnumC61722i("VARIANT1", 2, 1);

    /* renamed from: h */
    public static final EnumC61722i f245441h = new EnumC61722i("VARIANT2", 3, 2);

    /* renamed from: i */
    public static final EnumC61722i f245442i = new EnumC61722i("VARIANT3", 4, 3);

    /* renamed from: j */
    public static final EnumC61722i f245443j = new EnumC61722i("VARIANT4", 5, 4);

    /* renamed from: k */
    public static final /* synthetic */ EnumC61722i[] f245444k;

    /* renamed from: l */
    public static final /* synthetic */ EnumEntries f245445l;

    /* renamed from: d, reason: from kotlin metadata */
    public final int value;

    static {
        EnumC61722i[] enumC61722iArrM192521a = m192521a();
        f245444k = enumC61722iArrM192521a;
        f245445l = EnumEntriesKt.m123683a(enumC61722iArrM192521a);
    }

    public EnumC61722i(String str, int i14, int i15) {
        this.value = i15;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC61722i[] m192521a() {
        return new EnumC61722i[]{f245438e, f245439f, f245440g, f245441h, f245442i, f245443j};
    }

    public static EnumC61722i valueOf(String str) {
        return (EnumC61722i) Enum.valueOf(EnumC61722i.class, str);
    }

    public static EnumC61722i[] values() {
        return (EnumC61722i[]) f245444k.clone();
    }

    @Override // pz2.InterfaceC61714a
    public int value() {
        return C41123b.m123969g(this.value, 0);
    }
}
