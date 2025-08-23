package bq1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.tokens.C18515R;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: LoadingModels.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, m122960d2 = {"Lbq1/c;", "", "", "iconRes", "<init>", "(Ljava/lang/String;II)V", "d", "I", "b", "()I", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: bq1.c */
/* loaded from: classes18.dex */
public final class EnumC6857c {

    /* renamed from: e */
    public static final EnumC6857c f35794e = new EnumC6857c("Hotels", 0, C18515R.drawable.icon__lob_hotels);

    /* renamed from: f */
    public static final EnumC6857c f35795f = new EnumC6857c("Flights", 1, C18515R.drawable.icon__lob_flights);

    /* renamed from: g */
    public static final EnumC6857c f35796g = new EnumC6857c("Activities", 2, C18515R.drawable.icon__lob_activities);

    /* renamed from: h */
    public static final EnumC6857c f35797h = new EnumC6857c("GroundTransfer", 3, C18515R.drawable.icon__airport_shuttle);

    /* renamed from: i */
    public static final EnumC6857c f35798i = new EnumC6857c("Car", 4, C18515R.drawable.icon__lob_cars);

    /* renamed from: j */
    public static final /* synthetic */ EnumC6857c[] f35799j;

    /* renamed from: k */
    public static final /* synthetic */ EnumEntries f35800k;

    /* renamed from: d, reason: from kotlin metadata */
    public final int iconRes;

    static {
        EnumC6857c[] enumC6857cArrM29512a = m29512a();
        f35799j = enumC6857cArrM29512a;
        f35800k = EnumEntriesKt.m123683a(enumC6857cArrM29512a);
    }

    public EnumC6857c(String str, int i14, int i15) {
        this.iconRes = i15;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC6857c[] m29512a() {
        return new EnumC6857c[]{f35794e, f35795f, f35796g, f35797h, f35798i};
    }

    public static EnumC6857c valueOf(String str) {
        return (EnumC6857c) Enum.valueOf(EnumC6857c.class, str);
    }

    public static EnumC6857c[] values() {
        return (EnumC6857c[]) f35799j.clone();
    }

    /* renamed from: b, reason: from getter */
    public final int getIconRes() {
        return this.iconRes;
    }
}
