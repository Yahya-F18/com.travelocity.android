package ci3;

import android.text.method.PasswordTransformationMethod;
import android.util.Patterns;
import android.view.View;
import android.widget.TextView;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.text.C41395a;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import ti3.C72602a;

/* compiled from: SensitiveUserDataUtils.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\u000bJ\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\tH\u0002¢\u0006\u0004\b\r\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000e\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000f\u0010\u000bJ\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0010\u0010\u000b¨\u0006\u0011"}, m122960d2 = {"Lci3/d;", "", "<init>", "()V", "Landroid/view/View;", "view", "", "g", "(Landroid/view/View;)Z", "Landroid/widget/TextView;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroid/widget/TextView;)Z", "b", "d", PhoneLaunchActivity.TAG, "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: ci3.d */
/* loaded from: classes7.dex */
public final class C8254d {

    /* renamed from: a */
    @NotNull
    public static final C8254d f42282a = new C8254d();

    @JvmStatic
    /* renamed from: g */
    public static final boolean m33738g(View view) {
        if (C72602a.m228783d(C8254d.class)) {
            return false;
        }
        try {
            if (!(view instanceof TextView)) {
                return false;
            }
            C8254d c8254d = f42282a;
            if (c8254d.m33741c((TextView) view) || c8254d.m33739a((TextView) view) || c8254d.m33742d((TextView) view) || c8254d.m33744f((TextView) view) || c8254d.m33743e((TextView) view)) {
                return true;
            }
            return c8254d.m33740b((TextView) view);
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C8254d.class);
            return false;
        }
    }

    /* renamed from: a */
    public final boolean m33739a(TextView view) {
        int i14;
        if (C72602a.m228783d(this)) {
            return false;
        }
        try {
            String strReplace = new Regex("\\s").replace(C8256f.m33757k(view), "");
            int length = strReplace.length();
            if (length >= 12 && length <= 19) {
                int i15 = length - 1;
                if (i15 >= 0) {
                    boolean z14 = false;
                    i14 = 0;
                    while (true) {
                        int i16 = i15 - 1;
                        char cCharAt = strReplace.charAt(i15);
                        if (!Character.isDigit(cCharAt)) {
                            return false;
                        }
                        int iM130380e = C41395a.m130380e(cCharAt);
                        if (z14 && (iM130380e = iM130380e * 2) > 9) {
                            iM130380e = (iM130380e % 10) + 1;
                        }
                        i14 += iM130380e;
                        z14 = !z14;
                        if (i16 < 0) {
                            break;
                        }
                        i15 = i16;
                    }
                } else {
                    i14 = 0;
                }
                if (i14 % 10 == 0) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
            return false;
        }
    }

    /* renamed from: b */
    public final boolean m33740b(TextView view) {
        if (C72602a.m228783d(this)) {
            return false;
        }
        try {
            if (view.getInputType() == 32) {
                return true;
            }
            String strM33757k = C8256f.m33757k(view);
            if (strM33757k != null && strM33757k.length() != 0) {
                return Patterns.EMAIL_ADDRESS.matcher(strM33757k).matches();
            }
            return false;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
            return false;
        }
    }

    /* renamed from: c */
    public final boolean m33741c(TextView view) {
        if (C72602a.m228783d(this)) {
            return false;
        }
        try {
            if (view.getInputType() == 128) {
                return true;
            }
            return view.getTransformationMethod() instanceof PasswordTransformationMethod;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
            return false;
        }
    }

    /* renamed from: d */
    public final boolean m33742d(TextView view) {
        if (C72602a.m228783d(this)) {
            return false;
        }
        try {
            return view.getInputType() == 96;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
            return false;
        }
    }

    /* renamed from: e */
    public final boolean m33743e(TextView view) {
        if (C72602a.m228783d(this)) {
            return false;
        }
        try {
            return view.getInputType() == 3;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
            return false;
        }
    }

    /* renamed from: f */
    public final boolean m33744f(TextView view) {
        if (C72602a.m228783d(this)) {
            return false;
        }
        try {
            return view.getInputType() == 112;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
            return false;
        }
    }
}
