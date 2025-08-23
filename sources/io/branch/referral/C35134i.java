package io.branch.referral;

import android.util.Log;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.BranchConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import cs3.InterfaceC20623a;
import java.io.PrintWriter;
import java.io.StringWriter;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BranchLogger.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u000bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u000b\u0010\bJ\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\f\u0010\bJ\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\r\u0010\bJ\u0017\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018R(\u0010\u001f\u001a\u00020\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0007\u0010\u0019\u0012\u0004\b\u001e\u0010\u0003\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR(\u0010%\u001a\u00020\u00148\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u001a\u0010 \u0012\u0004\b$\u0010\u0003\u001a\u0004\b!\u0010\u0018\"\u0004\b\"\u0010#R*\u0010'\u001a\u0004\u0018\u00010&8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b'\u0010(\u0012\u0004\b-\u0010\u0003\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,¨\u0006."}, m122960d2 = {"Lio/branch/referral/i;", "", "<init>", "()V", "", GrowthMobileProviderImpl.MESSAGE, "", "b", "(Ljava/lang/String;)V", "m", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "l", "e", "Ljava/lang/Exception;", "exception", "j", "(Ljava/lang/Exception;)Ljava/lang/String;", "Lio/branch/referral/i$a;", BranchConstants.BRANCH_EVENT_LEVEL, "", "i", "(Lio/branch/referral/i$a;)Z", "k", "()Z", "Lio/branch/referral/i$a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lio/branch/referral/i$a;", "h", "(Lio/branch/referral/i$a;)V", "getLoggingLevel$annotations", "loggingLevel", "Z", "getLoggingEnabled", "g", "(Z)V", "getLoggingEnabled$annotations", "loggingEnabled", "Lcs3/a;", "loggerCallback", "Lcs3/a;", "getLoggerCallback", "()Lcs3/a;", PhoneLaunchActivity.TAG, "(Lcs3/a;)V", "getLoggerCallback$annotations", "Branch-SDK_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
/* renamed from: io.branch.referral.i */
/* loaded from: classes11.dex */
public final class C35134i {

    /* renamed from: a */
    @NotNull
    public static final C35134i f133788a = new C35134i();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static a loggingLevel = a.DEBUG;

    /* renamed from: c, reason: from kotlin metadata */
    public static boolean loggingEnabled;

    /* compiled from: BranchLogger.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\r\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, m122960d2 = {"Lio/branch/referral/i$a;", "", "", BranchConstants.BRANCH_EVENT_LEVEL, "<init>", "(Ljava/lang/String;II)V", "d", "I", "b", "()I", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "Branch-SDK_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
    /* renamed from: io.branch.referral.i$a */
    public enum a {
        ERROR(1),
        WARN(2),
        INFO(3),
        DEBUG(4),
        VERBOSE(5);


        /* renamed from: d, reason: from kotlin metadata */
        public final int level;

        a(int i14) {
            this.level = i14;
        }

        /* renamed from: b, reason: from getter */
        public final int getLevel() {
            return this.level;
        }
    }

    @JvmStatic
    /* renamed from: a */
    public static final void m105067a(String message) {
        if (loggingEnabled) {
            C35134i c35134i = f133788a;
            if (!c35134i.m105078i(a.DEBUG) || message == null || message.length() <= 0 || c35134i.m105079k()) {
                return;
            }
            Log.d("BranchSDK", message);
        }
    }

    @JvmStatic
    /* renamed from: b */
    public static final void m105068b(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (loggingEnabled) {
            C35134i c35134i = f133788a;
            if (!c35134i.m105078i(a.ERROR) || message.length() <= 0 || c35134i.m105079k()) {
                return;
            }
            Log.e("BranchSDK", message);
        }
    }

    @NotNull
    /* renamed from: c */
    public static final a m105069c() {
        return loggingLevel;
    }

    @JvmStatic
    /* renamed from: d */
    public static final void m105070d(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (loggingEnabled) {
            C35134i c35134i = f133788a;
            if (!c35134i.m105078i(a.INFO) || message.length() <= 0 || c35134i.m105079k()) {
                return;
            }
            Log.i("BranchSDK", message);
        }
    }

    @JvmStatic
    /* renamed from: e */
    public static final void m105071e(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (message.length() <= 0 || f133788a.m105079k()) {
            return;
        }
        Log.i("BranchSDK", message);
    }

    /* renamed from: g */
    public static final void m105073g(boolean z14) {
        loggingEnabled = z14;
    }

    /* renamed from: h */
    public static final void m105074h(@NotNull a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<set-?>");
        loggingLevel = aVar;
    }

    @JvmStatic
    @NotNull
    /* renamed from: j */
    public static final String m105075j(@NotNull Exception exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        StringWriter stringWriter = new StringWriter();
        exception.printStackTrace(new PrintWriter(stringWriter));
        return stringWriter.toString();
    }

    @JvmStatic
    /* renamed from: l */
    public static final void m105076l(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (loggingEnabled) {
            C35134i c35134i = f133788a;
            if (!c35134i.m105078i(a.VERBOSE) || message.length() <= 0 || c35134i.m105079k()) {
                return;
            }
            Log.v("BranchSDK", message);
        }
    }

    @JvmStatic
    /* renamed from: m */
    public static final void m105077m(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (loggingEnabled) {
            C35134i c35134i = f133788a;
            if (!c35134i.m105078i(a.WARN) || message.length() <= 0 || c35134i.m105079k()) {
                return;
            }
            Log.w("BranchSDK", message);
        }
    }

    /* renamed from: i */
    public final boolean m105078i(a level) {
        return level.getLevel() <= loggingLevel.getLevel();
    }

    /* renamed from: k */
    public final boolean m105079k() {
        return false;
    }

    /* renamed from: f */
    public static final void m105072f(InterfaceC20623a interfaceC20623a) {
    }
}
