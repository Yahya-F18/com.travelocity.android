package eq3;

import com.expedia.account.signin.viewmodel.MFADialogViewModel;
import com.expedia.bookings.data.SuggestionResultType;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.packages.psr.common.MapConstants;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import org.joda.time.DateTimeConstants;

/* compiled from: ErrorCorrection.java */
/* renamed from: eq3.i */
/* loaded from: classes11.dex */
public final class C25475i {

    /* renamed from: a */
    public static final int[] f91863a = {5, 7, 10, 11, 12, 14, 18, 20, 24, 28, 36, 42, 48, 56, 62, 68};

    /* renamed from: b */
    public static final int[][] f91864b = {new int[]{228, 48, 15, OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_NEW_GROUP_ADDED, 62}, new int[]{23, 68, 144, 134, 240, 92, 254}, new int[]{28, 24, 185, 166, 223, 248, 116, SuggestionResultType.REGION, 110, 61}, new int[]{175, 138, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_CONSENT_EXPIRED, 12, 194, DateTimeConstants.HOURS_PER_WEEK, 39, 245, 60, 97, Constants.SWIPE_MIN_DISTANCE}, new int[]{41, 153, 158, 91, 61, 42, 142, 213, 97, 178, 100, 242}, new int[]{156, 97, 192, 252, 95, 9, 157, 119, 138, 45, 18, 186, 83, 185}, new int[]{83, 195, 100, 39, 188, 75, 66, 61, 241, 213, 109, 129, 94, 254, 225, 48, 90, 188}, new int[]{15, 195, 244, 9, 233, 71, DateTimeConstants.HOURS_PER_WEEK, 2, 188, 160, 153, 145, 253, 79, 108, 82, 27, 174, 186, MapConstants.MAP_PADDING}, new int[]{52, 190, 88, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_CONSENT_EXPIRED, 109, 39, 176, 21, 155, 197, 251, 223, 155, 21, 5, MapConstants.MAP_PADDING, 254, 124, 12, 181, 184, 96, 50, 193}, new int[]{OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_NEW_GROUP_ADDED, MFADialogViewModel.CHALLENGE, 43, 97, 71, 96, 103, 174, 37, 151, 170, 53, 75, 34, 249, 121, 17, 138, 110, 213, 141, ModuleDescriptor.MODULE_VERSION, Constants.SWIPE_MIN_DISTANCE, 151, 233, DateTimeConstants.HOURS_PER_WEEK, 93, SuggestionResultType.REGION}, new int[]{245, 127, 242, 218, 130, Constants.SWIPE_THRESHOLD_VELOCITY, 162, 181, 102, Constants.SWIPE_MIN_DISTANCE, 84, 179, PhoneLaunchActivity.RequestCodeConstants.LEARN_MORE_ABOUT_LOYALTY_REQUEST_CODE, 251, 80, 182, 229, 18, 2, 4, 68, 33, 101, 137, 95, 119, 115, 44, 175, 184, 59, 25, 225, 98, 81, 112}, new int[]{77, 193, 137, 31, 19, 38, 22, 153, 247, 105, 122, 2, 245, 133, 242, 8, 175, 95, 100, 9, 167, 105, 214, OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_NEW_GROUP_ADDED, 57, 121, 21, 1, 253, 57, 54, 101, 248, 202, 69, 50, 150, 177, 226, 5, 9, 5}, new int[]{245, 132, MapConstants.MAP_PADDING, 223, 96, 32, 117, 22, 238, 133, 238, MFADialogViewModel.CHALLENGE, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_CONSENT_EXPIRED, 188, 237, 87, 191, 106, 16, 147, 118, 23, 37, 90, 170, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_CONSENT_EXPIRED, 131, 88, Constants.SWIPE_MIN_DISTANCE, 100, 66, 138, 186, 240, 82, 44, 176, 87, 187, 147, 160, 175, 69, 213, 92, 253, 225, 19}, new int[]{175, 9, 223, 238, 12, 17, PhoneLaunchActivity.RequestCodeConstants.LEARN_MORE_ABOUT_LOYALTY_REQUEST_CODE, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_BACKWARD_COMPATIBILITY, 100, 29, 175, 170, 230, 192, 215, 235, 150, 159, 36, 223, 38, 200, 132, 54, 228, 146, 218, 234, 117, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_RE_CONSENT_EXPIRED, 29, 232, 144, 238, 22, 150, 201, 117, 62, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SYNC_FAILED, 164, 13, 137, 245, 127, 67, 247, 28, 155, 43, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_RE_CONSENT_EXPIRED, 107, 233, 53, 143, 46}, new int[]{242, 93, 169, 50, 144, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SHOW_PC_CALLED, 39, 118, 202, 188, 201, 189, 143, 108, 196, 37, 185, 112, 134, 230, 245, 63, 197, 190, Constants.SWIPE_THRESHOLD_VELOCITY, 106, 185, 221, 175, 64, 114, 71, 161, 44, 147, 6, 27, 218, 51, 63, 87, 10, 40, 130, 188, 17, 163, 31, 176, 170, 4, 107, 232, 7, 94, 166, 224, 124, 86, 47, 11, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_TC_STRING_EXPIRED}, new int[]{PhoneLaunchActivity.RequestCodeConstants.LEARN_MORE_ABOUT_LOYALTY_REQUEST_CODE, 228, 173, 89, 251, 149, 159, 56, 89, 33, 147, 244, 154, 36, 73, 127, 213, ModuleDescriptor.MODULE_VERSION, 248, 180, 234, 197, 158, 177, 68, 122, 93, 213, 15, 160, 227, 236, 66, 139, 153, 185, 202, 167, 179, 25, PhoneLaunchActivity.RequestCodeConstants.LEARN_MORE_ABOUT_LOYALTY_REQUEST_CODE, 232, 96, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SHOW_PC_CALLED, MFADialogViewModel.CHALLENGE, ModuleDescriptor.MODULE_VERSION, 223, 239, 181, 241, 59, 52, MapConstants.MAP_PADDING, 25, 49, 232, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_NEW_GROUP_ADDED, 189, 64, 54, 108, 153, 132, 63, 96, 103, 82, 186}};

    /* renamed from: c */
    public static final int[] f91865c = new int[256];

    /* renamed from: d */
    public static final int[] f91866d = new int[SuggestionResultType.REGION];

    static {
        int i14 = 1;
        for (int i15 = 0; i15 < 255; i15++) {
            f91866d[i15] = i14;
            f91865c[i14] = i15;
            i14 <<= 1;
            if (i14 >= 256) {
                i14 ^= Constants.LX_SHOW_DEFAULT_SEARCH_RESULT_CODE;
            }
        }
    }

    /* renamed from: a */
    public static String m75546a(CharSequence charSequence, int i14) {
        return m75547b(charSequence, 0, charSequence.length(), i14);
    }

    /* renamed from: b */
    public static String m75547b(CharSequence charSequence, int i14, int i15, int i16) {
        int i17;
        int i18;
        int i19 = 0;
        while (true) {
            int[] iArr = f91863a;
            if (i19 >= iArr.length) {
                i19 = -1;
                break;
            }
            if (iArr[i19] == i16) {
                break;
            }
            i19++;
        }
        if (i19 < 0) {
            throw new IllegalArgumentException("Illegal number of error correction codewords specified: ".concat(String.valueOf(i16)));
        }
        int[] iArr2 = f91864b[i19];
        char[] cArr = new char[i16];
        for (int i24 = 0; i24 < i16; i24++) {
            cArr[i24] = 0;
        }
        for (int i25 = i14; i25 < i14 + i15; i25++) {
            int i26 = i16 - 1;
            int iCharAt = cArr[i26] ^ charSequence.charAt(i25);
            while (i26 > 0) {
                if (iCharAt == 0 || (i18 = iArr2[i26]) == 0) {
                    cArr[i26] = cArr[i26 - 1];
                } else {
                    char c14 = cArr[i26 - 1];
                    int[] iArr3 = f91866d;
                    int[] iArr4 = f91865c;
                    cArr[i26] = (char) (iArr3[(iArr4[iCharAt] + iArr4[i18]) % SuggestionResultType.REGION] ^ c14);
                }
                i26--;
            }
            if (iCharAt == 0 || (i17 = iArr2[0]) == 0) {
                cArr[0] = 0;
            } else {
                int[] iArr5 = f91866d;
                int[] iArr6 = f91865c;
                cArr[0] = (char) iArr5[(iArr6[iCharAt] + iArr6[i17]) % SuggestionResultType.REGION];
            }
        }
        char[] cArr2 = new char[i16];
        for (int i27 = 0; i27 < i16; i27++) {
            cArr2[i27] = cArr[(i16 - i27) - 1];
        }
        return String.valueOf(cArr2);
    }

    /* renamed from: c */
    public static String m75548c(String str, C25477k c25477k) {
        if (str.length() != c25477k.m75565a()) {
            throw new IllegalArgumentException("The number of codewords does not match the selected symbol");
        }
        StringBuilder sb4 = new StringBuilder(c25477k.m75565a() + c25477k.m75566c());
        sb4.append(str);
        int iMo75512f = c25477k.mo75512f();
        if (iMo75512f == 1) {
            sb4.append(m75546a(str, c25477k.m75566c()));
        } else {
            sb4.setLength(sb4.capacity());
            int[] iArr = new int[iMo75512f];
            int[] iArr2 = new int[iMo75512f];
            int[] iArr3 = new int[iMo75512f];
            int i14 = 0;
            while (i14 < iMo75512f) {
                int i15 = i14 + 1;
                iArr[i14] = c25477k.mo75511b(i15);
                iArr2[i14] = c25477k.m75567d(i15);
                iArr3[i14] = 0;
                if (i14 > 0) {
                    iArr3[i14] = iArr3[i14 - 1] + iArr[i14];
                }
                i14 = i15;
            }
            for (int i16 = 0; i16 < iMo75512f; i16++) {
                StringBuilder sb5 = new StringBuilder(iArr[i16]);
                for (int i17 = i16; i17 < c25477k.m75565a(); i17 += iMo75512f) {
                    sb5.append(str.charAt(i17));
                }
                String strM75546a = m75546a(sb5.toString(), iArr2[i16]);
                int i18 = i16;
                int i19 = 0;
                while (i18 < iArr2[i16] * iMo75512f) {
                    sb4.setCharAt(c25477k.m75565a() + i18, strM75546a.charAt(i19));
                    i18 += iMo75512f;
                    i19++;
                }
            }
        }
        return sb4.toString();
    }
}
