package kotlin.reflect.jvm.internal.impl.metadata.deserialization;

import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: BinaryVersion.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public abstract class BinaryVersion {

    /* renamed from: f */
    @NotNull
    public static final Companion f162667f = new Companion(null);

    /* renamed from: a */
    @NotNull
    public final int[] f162668a;

    /* renamed from: b */
    public final int f162669b;

    /* renamed from: c */
    public final int f162670c;

    /* renamed from: d */
    public final int f162671d;

    /* renamed from: e */
    @NotNull
    public final List<Integer> f162672e;

    /* compiled from: BinaryVersion.kt */
    @SourceDebugExtension
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public BinaryVersion(@NotNull int... numbers) {
        List<Integer> listM123527n;
        Intrinsics.checkNotNullParameter(numbers, "numbers");
        this.f162668a = numbers;
        Integer numM123253e0 = ArraysKt___ArraysKt.m123253e0(numbers, 0);
        this.f162669b = numM123253e0 != null ? numM123253e0.intValue() : -1;
        Integer numM123253e02 = ArraysKt___ArraysKt.m123253e0(numbers, 1);
        this.f162670c = numM123253e02 != null ? numM123253e02.intValue() : -1;
        Integer numM123253e03 = ArraysKt___ArraysKt.m123253e0(numbers, 2);
        this.f162671d = numM123253e03 != null ? numM123253e03.intValue() : -1;
        if (numbers.length <= 3) {
            listM123527n = C41063f.m123527n();
        } else {
            if (numbers.length > 1024) {
                throw new IllegalArgumentException("BinaryVersion with length more than 1024 are not supported. Provided length " + numbers.length + '.');
            }
            listM123527n = CollectionsKt.m123352q1(ArraysKt___ArraysJvmKt.m123145c(numbers).subList(3, numbers.length));
        }
        this.f162672e = listM123527n;
    }

    /* renamed from: a */
    public final int m127588a() {
        return this.f162669b;
    }

    /* renamed from: b */
    public final int m127589b() {
        return this.f162670c;
    }

    /* renamed from: c */
    public final boolean m127590c(int i14, int i15, int i16) {
        int i17 = this.f162669b;
        if (i17 > i14) {
            return true;
        }
        if (i17 < i14) {
            return false;
        }
        int i18 = this.f162670c;
        if (i18 > i15) {
            return true;
        }
        return i18 >= i15 && this.f162671d >= i16;
    }

    /* renamed from: d */
    public final boolean m127591d(@NotNull BinaryVersion version) {
        Intrinsics.checkNotNullParameter(version, "version");
        return m127590c(version.f162669b, version.f162670c, version.f162671d);
    }

    /* renamed from: e */
    public final boolean m127592e(int i14, int i15, int i16) {
        int i17 = this.f162669b;
        if (i17 < i14) {
            return true;
        }
        if (i17 > i14) {
            return false;
        }
        int i18 = this.f162670c;
        if (i18 < i15) {
            return true;
        }
        return i18 <= i15 && this.f162671d <= i16;
    }

    public boolean equals(Object obj) {
        if (obj == null || !Intrinsics.m123810e(getClass(), obj.getClass())) {
            return false;
        }
        BinaryVersion binaryVersion = (BinaryVersion) obj;
        return this.f162669b == binaryVersion.f162669b && this.f162670c == binaryVersion.f162670c && this.f162671d == binaryVersion.f162671d && Intrinsics.m123810e(this.f162672e, binaryVersion.f162672e);
    }

    /* renamed from: f */
    public final boolean m127593f(@NotNull BinaryVersion ourVersion) {
        Intrinsics.checkNotNullParameter(ourVersion, "ourVersion");
        int i14 = this.f162669b;
        return i14 == 0 ? ourVersion.f162669b == 0 && this.f162670c == ourVersion.f162670c : i14 == ourVersion.f162669b && this.f162670c <= ourVersion.f162670c;
    }

    @NotNull
    /* renamed from: g */
    public final int[] m127594g() {
        return this.f162668a;
    }

    public int hashCode() {
        int i14 = this.f162669b;
        int i15 = i14 + (i14 * 31) + this.f162670c;
        int i16 = i15 + (i15 * 31) + this.f162671d;
        return i16 + (i16 * 31) + this.f162672e.hashCode();
    }

    @NotNull
    public String toString() {
        int[] iArrM127594g = m127594g();
        ArrayList arrayList = new ArrayList();
        for (int i14 : iArrM127594g) {
            if (i14 == -1) {
                break;
            }
            arrayList.add(Integer.valueOf(i14));
        }
        return arrayList.isEmpty() ? "unknown" : CollectionsKt.m123302E0(arrayList, TypeaheadConstants.DOT_VALUE, null, null, 0, null, null, 62, null);
    }
}
