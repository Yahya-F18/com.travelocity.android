package androidx.compose.p019ui.graphics;

import android.graphics.BlendMode;
import androidx.compose.p019ui.graphics.C3237w;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.maps.model.PinConfig;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: AndroidBlendMode.android.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0016\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0001ø\u0001\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0004\u001a\u00020\u0000*\u00020\u0001H\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0006"}, m122960d2 = {"Landroidx/compose/ui/graphics/w;", "Landroid/graphics/BlendMode;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)Landroid/graphics/BlendMode;", "b", "(Landroid/graphics/BlendMode;)I", "ui-graphics_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.graphics.a */
/* loaded from: classes.dex */
public final class C3149a {

    /* compiled from: AndroidBlendMode.android.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.graphics.a$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f18058a;

        static {
            int[] iArr = new int[BlendMode.values().length];
            try {
                iArr[BlendMode.CLEAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[BlendMode.SRC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[BlendMode.DST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[BlendMode.SRC_OVER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[BlendMode.DST_OVER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[BlendMode.SRC_IN.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[BlendMode.DST_IN.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[BlendMode.SRC_OUT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[BlendMode.DST_OUT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[BlendMode.SRC_ATOP.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[BlendMode.DST_ATOP.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[BlendMode.XOR.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[BlendMode.PLUS.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[BlendMode.MODULATE.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[BlendMode.SCREEN.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[BlendMode.OVERLAY.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[BlendMode.DARKEN.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[BlendMode.LIGHTEN.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[BlendMode.COLOR_DODGE.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[BlendMode.COLOR_BURN.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr[BlendMode.HARD_LIGHT.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr[BlendMode.SOFT_LIGHT.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr[BlendMode.DIFFERENCE.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr[BlendMode.EXCLUSION.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr[BlendMode.MULTIPLY.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr[BlendMode.HUE.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr[BlendMode.SATURATION.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr[BlendMode.COLOR.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr[BlendMode.LUMINOSITY.ordinal()] = 29;
            } catch (NoSuchFieldError unused29) {
            }
            f18058a = iArr;
        }
    }

    @NotNull
    /* renamed from: a */
    public static final BlendMode m13143a(int i14) {
        C3237w.Companion companion = C3237w.INSTANCE;
        return C3237w.m13694E(i14, companion.m13726a()) ? BlendMode.CLEAR : C3237w.m13694E(i14, companion.m13749x()) ? BlendMode.SRC : C3237w.m13694E(i14, companion.m13732g()) ? BlendMode.DST : C3237w.m13694E(i14, companion.m13724B()) ? BlendMode.SRC_OVER : C3237w.m13694E(i14, companion.m13736k()) ? BlendMode.DST_OVER : C3237w.m13694E(i14, companion.m13751z()) ? BlendMode.SRC_IN : C3237w.m13694E(i14, companion.m13734i()) ? BlendMode.DST_IN : C3237w.m13694E(i14, companion.m13723A()) ? BlendMode.SRC_OUT : C3237w.m13694E(i14, companion.m13735j()) ? BlendMode.DST_OUT : C3237w.m13694E(i14, companion.m13750y()) ? BlendMode.SRC_ATOP : C3237w.m13694E(i14, companion.m13733h()) ? BlendMode.DST_ATOP : C3237w.m13694E(i14, companion.m13725C()) ? BlendMode.XOR : C3237w.m13694E(i14, companion.m13745t()) ? BlendMode.PLUS : C3237w.m13694E(i14, companion.m13742q()) ? BlendMode.MODULATE : C3237w.m13694E(i14, companion.m13747v()) ? BlendMode.SCREEN : C3237w.m13694E(i14, companion.m13744s()) ? BlendMode.OVERLAY : C3237w.m13694E(i14, companion.m13730e()) ? BlendMode.DARKEN : C3237w.m13694E(i14, companion.m13740o()) ? BlendMode.LIGHTEN : C3237w.m13694E(i14, companion.m13729d()) ? BlendMode.COLOR_DODGE : C3237w.m13694E(i14, companion.m13728c()) ? BlendMode.COLOR_BURN : C3237w.m13694E(i14, companion.m13738m()) ? BlendMode.HARD_LIGHT : C3237w.m13694E(i14, companion.m13748w()) ? BlendMode.SOFT_LIGHT : C3237w.m13694E(i14, companion.m13731f()) ? BlendMode.DIFFERENCE : C3237w.m13694E(i14, companion.m13737l()) ? BlendMode.EXCLUSION : C3237w.m13694E(i14, companion.m13743r()) ? BlendMode.MULTIPLY : C3237w.m13694E(i14, companion.m13739n()) ? BlendMode.HUE : C3237w.m13694E(i14, companion.m13746u()) ? BlendMode.SATURATION : C3237w.m13694E(i14, companion.m13727b()) ? BlendMode.COLOR : C3237w.m13694E(i14, companion.m13741p()) ? BlendMode.LUMINOSITY : BlendMode.SRC_OVER;
    }

    /* renamed from: b */
    public static final int m13144b(@NotNull BlendMode blendMode) {
        switch (a.f18058a[blendMode.ordinal()]) {
            case 1:
                return C3237w.INSTANCE.m13726a();
            case 2:
                return C3237w.INSTANCE.m13749x();
            case 3:
                return C3237w.INSTANCE.m13732g();
            case 4:
                return C3237w.INSTANCE.m13724B();
            case 5:
                return C3237w.INSTANCE.m13736k();
            case 6:
                return C3237w.INSTANCE.m13751z();
            case 7:
                return C3237w.INSTANCE.m13734i();
            case 8:
                return C3237w.INSTANCE.m13723A();
            case 9:
                return C3237w.INSTANCE.m13735j();
            case 10:
                return C3237w.INSTANCE.m13750y();
            case 11:
                return C3237w.INSTANCE.m13733h();
            case 12:
                return C3237w.INSTANCE.m13725C();
            case 13:
                return C3237w.INSTANCE.m13745t();
            case 14:
                return C3237w.INSTANCE.m13742q();
            case 15:
                return C3237w.INSTANCE.m13747v();
            case 16:
                return C3237w.INSTANCE.m13744s();
            case 17:
                return C3237w.INSTANCE.m13730e();
            case 18:
                return C3237w.INSTANCE.m13740o();
            case 19:
                return C3237w.INSTANCE.m13729d();
            case 20:
                return C3237w.INSTANCE.m13728c();
            case 21:
                return C3237w.INSTANCE.m13738m();
            case 22:
                return C3237w.INSTANCE.m13748w();
            case ConnectionResult.API_DISABLED /* 23 */:
                return C3237w.INSTANCE.m13731f();
            case 24:
                return C3237w.INSTANCE.m13737l();
            case 25:
                return C3237w.INSTANCE.m13743r();
            case PinConfig.BITMAP_WIDTH_DP /* 26 */:
                return C3237w.INSTANCE.m13739n();
            case 27:
                return C3237w.INSTANCE.m13746u();
            case Constants.MAX_NUMBER_OF_DAYS_SELECTED /* 28 */:
                return C3237w.INSTANCE.m13727b();
            case 29:
                return C3237w.INSTANCE.m13741p();
            default:
                return C3237w.INSTANCE.m13724B();
        }
    }
}
