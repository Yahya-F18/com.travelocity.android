package s72;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import md0.sn3;
import md3.EnumC52075c;
import org.jetbrains.annotations.NotNull;

/* compiled from: TextThemeExtensions.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lmd0/sn3;", "Lmd3/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lmd0/sn3;)Lmd3/c;", "common_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: s72.m */
/* loaded from: classes19.dex */
public final class C68037m {

    /* compiled from: TextThemeExtensions.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s72.m$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f272075a;

        static {
            int[] iArr = new int[sn3.values().length];
            try {
                iArr[sn3.f200935l.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[sn3.f200936m.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[sn3.f200934k.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[sn3.f200933j.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[sn3.f200932i.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[sn3.f200931h.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[sn3.f200930g.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f272075a = iArr;
        }
    }

    @NotNull
    /* renamed from: a */
    public static final EnumC52075c m213518a(sn3 sn3Var) {
        switch (sn3Var == null ? -1 : a.f272075a[sn3Var.ordinal()]) {
            case 1:
                return EnumC52075c.f208142m;
            case 2:
                return EnumC52075c.f208143n;
            case 3:
                return EnumC52075c.f208136g;
            case 4:
                return EnumC52075c.f208137h;
            case 5:
                return EnumC52075c.f208138i;
            case 6:
                return EnumC52075c.f208140k;
            case 7:
                return EnumC52075c.f208135f;
            default:
                return EnumC52075c.f208134e;
        }
    }
}
