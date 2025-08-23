package oi3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Arrays;
import java.util.EnumSet;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SmartLoginOption.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\t\n\u0002\b\f\b\u0086\u0001\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\b¨\u0006\u000e"}, m122960d2 = {"Loi3/h0;", "", "", "value", "<init>", "(Ljava/lang/String;IJ)V", "d", "J", "i", "()J", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: oi3.h0 */
/* loaded from: classes8.dex */
public enum EnumC57563h0 {
    None(0),
    Enabled(1),
    RequireConfirm(2);


    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: f */
    @NotNull
    public static final EnumSet<EnumC57563h0> f228799f;

    /* renamed from: d, reason: from kotlin metadata */
    public final long value;

    /* compiled from: SmartLoginOption.kt */
    @Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Loi3/h0$a;", "", "<init>", "()V", "", "bitmask", "Ljava/util/EnumSet;", "Loi3/h0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)Ljava/util/EnumSet;", "ALL", "Ljava/util/EnumSet;", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: oi3.h0$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        /* renamed from: a */
        public final EnumSet<EnumC57563h0> m179888a(long bitmask) {
            EnumSet<EnumC57563h0> result = EnumSet.noneOf(EnumC57563h0.class);
            Iterator it = EnumC57563h0.f228799f.iterator();
            while (it.hasNext()) {
                EnumC57563h0 enumC57563h0 = (EnumC57563h0) it.next();
                if ((enumC57563h0.getValue() & bitmask) != 0) {
                    result.add(enumC57563h0);
                }
            }
            Intrinsics.checkNotNullExpressionValue(result, "result");
            return result;
        }

        public Companion() {
        }
    }

    static {
        EnumSet<EnumC57563h0> enumSetAllOf = EnumSet.allOf(EnumC57563h0.class);
        Intrinsics.checkNotNullExpressionValue(enumSetAllOf, "allOf(SmartLoginOption::class.java)");
        f228799f = enumSetAllOf;
    }

    EnumC57563h0(long j14) {
        this.value = j14;
    }

    /* renamed from: values, reason: to resolve conflict with enum method */
    public static EnumC57563h0[] valuesCustom() {
        EnumC57563h0[] enumC57563h0ArrValuesCustom = values();
        return (EnumC57563h0[]) Arrays.copyOf(enumC57563h0ArrValuesCustom, enumC57563h0ArrValuesCustom.length);
    }

    /* renamed from: i, reason: from getter */
    public final long getValue() {
        return this.value;
    }
}
