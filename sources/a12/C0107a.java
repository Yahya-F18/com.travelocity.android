package a12;

import android.content.Intent;
import android.net.Uri;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: Intents.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a!\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a!\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0006\u0010\u0005\u001a!\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0007\u0010\u0005\u001a!\u0010\b\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\b\u0010\u0005\u001a!\u0010\t\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\t\u0010\u0005¨\u0006\n"}, m122960d2 = {"", "body", "subject", "Landroid/content/Intent;", "d", "(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;", PhoneLaunchActivity.TAG, "h", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "eg-share-sheet_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: a12.a */
/* loaded from: classes19.dex */
public final class C0107a {
    @NotNull
    /* renamed from: a */
    public static final Intent m312a(@NotNull String body, String str) {
        Intrinsics.checkNotNullParameter(body, "body");
        Intent intent = new Intent("android.intent.action.SENDTO");
        intent.setData(Uri.parse("mailto:"));
        intent.putExtra("android.intent.extra.SUBJECT", str);
        intent.putExtra("android.intent.extra.TEXT", body);
        return intent;
    }

    @NotNull
    /* renamed from: b */
    public static final Intent m313b(@NotNull String body, String str) {
        Intrinsics.checkNotNullParameter(body, "body");
        if (str != null) {
            String str2 = str + "\n" + body;
            if (str2 != null) {
                body = str2;
            }
        }
        Intent intent = new Intent();
        intent.setAction("android.intent.action.SEND");
        intent.putExtra("android.intent.extra.TEXT", body);
        intent.setType("text/plain");
        intent.setPackage(EnumC0108b.f517f.getCom.expedia.bookings.utils.Constants.SERVICE_PACKAGES java.lang.String());
        return intent;
    }

    /* renamed from: c */
    public static /* synthetic */ Intent m314c(String str, String str2, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            str2 = null;
        }
        return m313b(str, str2);
    }

    @NotNull
    /* renamed from: d */
    public static final Intent m315d(@NotNull String body, String str) {
        Intrinsics.checkNotNullParameter(body, "body");
        if (str != null) {
            String str2 = str + "\n" + body;
            if (str2 != null) {
                body = str2;
            }
        }
        Intent intent = new Intent();
        intent.setAction("android.intent.action.SEND");
        intent.putExtra("android.intent.extra.TEXT", body);
        intent.setType("text/plain");
        Intent intentCreateChooser = Intent.createChooser(intent, null);
        Intrinsics.checkNotNullExpressionValue(intentCreateChooser, "createChooser(...)");
        return intentCreateChooser;
    }

    /* renamed from: e */
    public static /* synthetic */ Intent m316e(String str, String str2, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            str2 = null;
        }
        return m315d(str, str2);
    }

    @NotNull
    /* renamed from: f */
    public static final Intent m317f(@NotNull String body, String str) {
        Intrinsics.checkNotNullParameter(body, "body");
        if (str != null) {
            String str2 = str + "\n" + body;
            if (str2 != null) {
                body = str2;
            }
        }
        Intent intent = new Intent("android.intent.action.SENDTO");
        intent.setData(Uri.parse("smsto:"));
        intent.putExtra("sms_body", body);
        return intent;
    }

    /* renamed from: g */
    public static /* synthetic */ Intent m318g(String str, String str2, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            str2 = null;
        }
        return m317f(str, str2);
    }

    @NotNull
    /* renamed from: h */
    public static final Intent m319h(@NotNull String body, String str) {
        Intrinsics.checkNotNullParameter(body, "body");
        if (str != null) {
            String str2 = str + "\n" + body;
            if (str2 != null) {
                body = str2;
            }
        }
        Intent intent = new Intent("android.intent.action.SEND");
        intent.putExtra("android.intent.extra.TEXT", body);
        intent.setType("text/plain");
        intent.setPackage(EnumC0108b.f516e.getCom.expedia.bookings.utils.Constants.SERVICE_PACKAGES java.lang.String());
        return intent;
    }

    /* renamed from: i */
    public static /* synthetic */ Intent m320i(String str, String str2, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            str2 = null;
        }
        return m319h(str, str2);
    }
}
