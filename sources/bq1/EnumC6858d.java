package bq1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.tokens.C18515R;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: LoadingModels.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u001d\b\u0002\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\b\u001a\u0004\b\f\u0010\nj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, m122960d2 = {"Lbq1/d;", "", "", "background", "iconTint", "<init>", "(Ljava/lang/String;III)V", "d", "I", "b", "()I", "e", "i", PhoneLaunchActivity.TAG, "g", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: bq1.d */
/* loaded from: classes18.dex */
public final class EnumC6858d {

    /* renamed from: f */
    public static final EnumC6858d f35802f = new EnumC6858d("Brand", 0, C18515R.color.brand__1, C18515R.color.brand__2);

    /* renamed from: g */
    public static final EnumC6858d f35803g = new EnumC6858d("Neutral", 1, C18515R.color.neutral__white, C18515R.color.brand__2);

    /* renamed from: h */
    public static final /* synthetic */ EnumC6858d[] f35804h;

    /* renamed from: i */
    public static final /* synthetic */ EnumEntries f35805i;

    /* renamed from: d, reason: from kotlin metadata */
    public final int background;

    /* renamed from: e, reason: from kotlin metadata */
    public final int iconTint;

    static {
        EnumC6858d[] enumC6858dArrM29514a = m29514a();
        f35804h = enumC6858dArrM29514a;
        f35805i = EnumEntriesKt.m123683a(enumC6858dArrM29514a);
    }

    public EnumC6858d(String str, int i14, int i15, int i16) {
        this.background = i15;
        this.iconTint = i16;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC6858d[] m29514a() {
        return new EnumC6858d[]{f35802f, f35803g};
    }

    public static EnumC6858d valueOf(String str) {
        return (EnumC6858d) Enum.valueOf(EnumC6858d.class, str);
    }

    public static EnumC6858d[] values() {
        return (EnumC6858d[]) f35804h.clone();
    }

    /* renamed from: b, reason: from getter */
    public final int getBackground() {
        return this.background;
    }

    /* renamed from: i, reason: from getter */
    public final int getIconTint() {
        return this.iconTint;
    }
}
