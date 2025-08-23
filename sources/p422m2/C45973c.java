package p422m2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FontScaleConverterTable.android.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0014\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\b\u0007\u0018\u0000 !2\u00020\u0001:\u0001\tB\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\f\u0010\nJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R \u0010\u001d\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\t\u0010\u0018\u0012\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0019\u0010\u001aR \u0010 \u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\f\u0010\u0018\u0012\u0004\b\u001f\u0010\u001c\u001a\u0004\b\u001e\u0010\u001a¨\u0006\""}, m122960d2 = {"Lm2/c;", "Lm2/a;", "", "fromSp", "toDp", "<init>", "([F[F)V", "", "dp", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(F)F", "sp", "b", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "[F", "getMFromSpValues", "()[F", "getMFromSpValues$annotations", "()V", "mFromSpValues", "getMToDpValues", "getMToDpValues$annotations", "mToDpValues", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "ui-unit_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: m2.c */
/* loaded from: classes.dex */
public final class C45973c implements InterfaceC45971a {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: d */
    public static final int f184835d = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final float[] mFromSpValues;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final float[] toDpValues;

    /* compiled from: FontScaleConverterTable.android.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lm2/c$a;", "", "<init>", "()V", "", "sourceValue", "", "sourceValues", "targetValues", "b", "(F[F[F)F", "ui-unit_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: m2.c$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: b */
        public final float m144841b(float sourceValue, float[] sourceValues, float[] targetValues) {
            float f14;
            float f15;
            float f16;
            float fM144842a;
            float fAbs = Math.abs(sourceValue);
            float fSignum = Math.signum(sourceValue);
            int iBinarySearch = Arrays.binarySearch(sourceValues, fAbs);
            if (iBinarySearch >= 0) {
                fM144842a = targetValues[iBinarySearch];
            } else {
                int i14 = -(iBinarySearch + 1);
                int i15 = i14 - 1;
                float f17 = 0.0f;
                if (i15 >= sourceValues.length - 1) {
                    float f18 = sourceValues[sourceValues.length - 1];
                    float f19 = targetValues[sourceValues.length - 1];
                    if (f18 == 0.0f) {
                        return 0.0f;
                    }
                    return sourceValue * (f19 / f18);
                }
                if (i15 == -1) {
                    f14 = sourceValues[0];
                    f16 = targetValues[0];
                    f15 = 0.0f;
                } else {
                    f17 = sourceValues[i15];
                    f14 = sourceValues[i14];
                    f15 = targetValues[i15];
                    f16 = targetValues[i14];
                }
                fM144842a = C45974d.f184838a.m144842a(f15, f16, f17, f14, fAbs);
            }
            return fSignum * fM144842a;
        }

        public Companion() {
        }
    }

    public C45973c(@NotNull float[] fArr, @NotNull float[] fArr2) {
        if (fArr.length != fArr2.length || fArr.length == 0) {
            throw new IllegalArgumentException("Array lengths must match and be nonzero");
        }
        this.mFromSpValues = fArr;
        this.toDpValues = fArr2;
    }

    @Override // p422m2.InterfaceC45971a
    /* renamed from: a */
    public float mo134857a(float dp4) {
        return INSTANCE.m144841b(dp4, this.toDpValues, this.mFromSpValues);
    }

    @Override // p422m2.InterfaceC45971a
    /* renamed from: b */
    public float mo134858b(float sp4) {
        return INSTANCE.m144841b(sp4, this.mFromSpValues, this.toDpValues);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || !(other instanceof C45973c)) {
            return false;
        }
        C45973c c45973c = (C45973c) other;
        return Arrays.equals(this.mFromSpValues, c45973c.mFromSpValues) && Arrays.equals(this.toDpValues, c45973c.toDpValues);
    }

    public int hashCode() {
        return (Arrays.hashCode(this.mFromSpValues) * 31) + Arrays.hashCode(this.toDpValues);
    }

    @NotNull
    public String toString() {
        StringBuilder sb4 = new StringBuilder();
        sb4.append("FontScaleConverter{fromSpValues=");
        String string = Arrays.toString(this.mFromSpValues);
        Intrinsics.checkNotNullExpressionValue(string, "toString(this)");
        sb4.append(string);
        sb4.append(", toDpValues=");
        String string2 = Arrays.toString(this.toDpValues);
        Intrinsics.checkNotNullExpressionValue(string2, "toString(this)");
        sb4.append(string2);
        sb4.append('}');
        return sb4.toString();
    }
}
