package uz2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sa.EnumC68109j;

/* compiled from: FetchStrategy.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Luz2/f;", "Lsa/j;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Luz2/f;)Lsa/j;", "shared-ui-core_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: uz2.g */
/* loaded from: classes2.dex */
public final class C76866g {

    /* compiled from: FetchStrategy.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: uz2.g$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f311919a;

        static {
            int[] iArr = new int[EnumC76865f.values().length];
            try {
                iArr[EnumC76865f.f311912d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC76865f.f311913e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC76865f.f311914f.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC76865f.f311915g.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC76865f.f311916h.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f311919a = iArr;
        }
    }

    @NotNull
    /* renamed from: a */
    public static final EnumC68109j m240765a(@NotNull EnumC76865f enumC76865f) {
        Intrinsics.checkNotNullParameter(enumC76865f, "<this>");
        int i14 = a.f311919a[enumC76865f.ordinal()];
        if (i14 == 1) {
            return EnumC68109j.f272419e;
        }
        if (i14 == 2) {
            return EnumC68109j.f272421g;
        }
        if (i14 == 3) {
            return EnumC68109j.f272418d;
        }
        if (i14 == 4) {
            return EnumC68109j.f272420f;
        }
        if (i14 == 5) {
            return EnumC68109j.f272422h;
        }
        throw new NoWhenBranchMatchedException();
    }
}
