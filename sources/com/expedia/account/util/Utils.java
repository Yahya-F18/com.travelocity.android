package com.expedia.account.util;

import android.content.Context;
import android.os.ResultReceiver;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;
import com.expedia.bookings.webview.WebViewConstants;
import com.p063eg.android.p064ui.components.input.UDSFormField;
import java.util.Locale;
import jr3.C37921a;
import okhttp3.HttpUrl;

/* loaded from: classes3.dex */
public class Utils {
    public static void brandHint(TextView textView, String str) {
        textView.setHint(C37921a.m113653e(textView.getHint()).m113664n("brand", str).m113657b());
    }

    public static void brandText(TextView textView, String str) {
        textView.setText(C37921a.m113653e(textView.getText()).m113664n("brand", str).m113657b());
    }

    public static String generateInitials(String str, String str2, String str3, String str4) {
        String strGenerateInitials;
        String strGenerateInitials2 = generateInitials(str, str2);
        return strGenerateInitials2 != null ? strGenerateInitials2 : (str3 == null || (strGenerateInitials = generateInitials(str3.split("\\s+"))) == null) ? generateInitials(str4) : strGenerateInitials;
    }

    public static int getStatusBarHeight(Context context) {
        int identifier = context.getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            return context.getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    public static void hideKeyboard(View view) {
        ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
    }

    public static boolean isAtLeastBarelyPassableEmailAddress(String str) {
        return str != null && str.matches(".+?@.+?\\..+");
    }

    public static boolean isConversationMessagesLink(String str) {
        HttpUrl httpUrl = HttpUrl.parse(str);
        if (httpUrl == null) {
            return false;
        }
        return httpUrl.encodedPath().contains("traveler/th/inbox/conversation/") || httpUrl.encodedPath().contains("messages?vrbex=true&native=true");
    }

    public static boolean isPreBundlePackagesLink(String str) {
        HttpUrl httpUrl = HttpUrl.parse(str);
        if (httpUrl == null) {
            return false;
        }
        return httpUrl.encodedPath().contains(WebViewConstants.PDP_URL);
    }

    public static boolean isVacLink(String str) {
        HttpUrl httpUrl = HttpUrl.parse(str);
        if (httpUrl == null) {
            return false;
        }
        return httpUrl.getUrl().contains("vap.expedia.com/vac-wrapper") || httpUrl.getUrl().contains("vap.expedia.com/vac-mp");
    }

    public static C37921a obtainBrandedPhrase(Context context, int i14, String str) {
        return C37921a.m113651c(context, i14).m113664n("brand", str);
    }

    public static CharSequence obtainPasswordErrorMessage(Context context, int i14) {
        return C37921a.m113651c(context, i14).m113663m("minlen", 8).m113663m("maxlen", 30).m113657b();
    }

    public static boolean passwordIsValidForAccountCreation(String str) {
        return str.length() >= 8 && str.length() <= 30;
    }

    public static boolean passwordIsValidForAccountSignIn(String str) {
        return str.length() >= 6 && str.length() <= 30;
    }

    public static void showKeyboard(View view, ResultReceiver resultReceiver) {
        Context context = view.getContext();
        if (context.getResources().getConfiguration().hardKeyboardHidden == 2) {
            InputMethodManager inputMethodManager = (InputMethodManager) context.getSystemService("input_method");
            if (resultReceiver != null) {
                inputMethodManager.showSoftInput(view, 1, resultReceiver);
            } else {
                inputMethodManager.showSoftInput(view, 1);
            }
        }
    }

    private static boolean startsWithAcceptableCharacter(String str) {
        if (str == null || str.length() < 1) {
            return false;
        }
        return !InvalidCharacterTextWatcher.INVALID_CHARACTER_PATTERN.matcher(str.substring(0, 1)).find();
    }

    private static String generateInitials(String... strArr) {
        if (strArr == null || strArr.length == 0) {
            return null;
        }
        String str = "";
        if (startsWithAcceptableCharacter(strArr[0])) {
            str = "" + strArr[0].substring(0, 1);
        }
        if (strArr.length > 1 && startsWithAcceptableCharacter(strArr[strArr.length - 1])) {
            str = str + strArr[strArr.length - 1].substring(0, 1);
        }
        if (str.length() == 0) {
            return null;
        }
        return str.toUpperCase(Locale.getDefault());
    }

    public static void brandHint(UDSFormField uDSFormField, String str) {
        uDSFormField.setLabel(C37921a.m113653e(uDSFormField.getLabel()).m113664n("brand", str).m113657b());
    }
}
