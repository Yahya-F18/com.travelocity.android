package ni3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import java.util.Arrays;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: TournamentSortOrder.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u0007j\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lni3/c;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "toString", "()Ljava/lang/String;", "d", "Ljava/lang/String;", "getRawValue", "e", PhoneLaunchActivity.TAG, "facebook-gamingservices_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: ni3.c */
/* loaded from: classes8.dex */
public enum EnumC55223c {
    LowerIsBetter("LOWER_IS_BETTER"),
    HigherIsBetter("HIGHER_IS_BETTER");


    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    EnumC55223c(String str) {
        this.rawValue = str;
    }

    /* renamed from: values, reason: to resolve conflict with enum method */
    public static EnumC55223c[] valuesCustom() {
        EnumC55223c[] enumC55223cArrValuesCustom = values();
        return (EnumC55223c[]) Arrays.copyOf(enumC55223cArrValuesCustom, enumC55223cArrValuesCustom.length);
    }

    @Override // java.lang.Enum
    @NotNull
    public String toString() {
        return this.rawValue;
    }
}
