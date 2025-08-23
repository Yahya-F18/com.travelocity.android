package a12;

import a12.AbstractC0109c;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.provider.Telephony;
import androidx.compose.p019ui.graphics.C3177h;
import androidx.compose.p019ui.graphics.InterfaceC3155b1;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.InterfaceC3438a1;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.result.ActivityResult;
import b12.C5856a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.shareduicomponents.egsharesheet.C9219R;
import kotlin.C20502s;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p163d.C21024h;
import p167d3.C21210b;
import p607t1.C71330i;
import p724x1.C81400d;

/* compiled from: Shares.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0019\u0010\b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\b\u0010\u0007\u001a7\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u000e\u0010\u000f\u001aA\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0017\u0010!\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020\u0005H\u0007¢\u0006\u0004\b!\u0010\"¨\u0006#"}, m122960d2 = {"La12/d;", "shareType", "La12/c;", "e", "(La12/d;Landroidx/compose/runtime/a;I)La12/c;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(La12/d;Landroidx/compose/runtime/a;I)Ljava/lang/String;", "d", "body", "subject", "Landroid/net/Uri;", "fileUri", "Landroid/content/Intent;", "b", "(La12/d;Ljava/lang/String;Ljava/lang/String;Landroid/net/Uri;)Landroid/content/Intent;", "Lb12/a;", "productData", "Landroid/content/Context;", "context", "Ld/h;", "Landroidx/activity/result/ActivityResult;", "launcher", "Landroidx/compose/ui/platform/a1;", "clipboardManager", "", PhoneLaunchActivity.TAG, "(La12/d;Lb12/a;Landroid/content/Context;Ld/h;Landroidx/compose/ui/platform/a1;)V", "", "h", "(La12/d;Landroidx/compose/runtime/a;I)Z", "packageName", "Landroidx/compose/ui/graphics/b1;", "g", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)Landroidx/compose/ui/graphics/b1;", "eg-share-sheet_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: a12.e */
/* loaded from: classes19.dex */
public final class C0111e {

    /* compiled from: Shares.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: a12.e$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f531a;

        static {
            int[] iArr = new int[EnumC0110d.values().length];
            try {
                iArr[EnumC0110d.f523d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC0110d.f524e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC0110d.f525f.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC0110d.f526g.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC0110d.f527h.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumC0110d.f528i.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f531a = iArr;
        }
    }

    @NotNull
    /* renamed from: a */
    public static final String m326a(@NotNull EnumC0110d shareType, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
        String strM223057b;
        Intrinsics.checkNotNullParameter(shareType, "shareType");
        interfaceC3048a.mo12271u(-451728800);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-451728800, i14, -1, "com.eg.shareduicomponents.egsharesheet.constants.getAppDisplayName (Shares.kt:44)");
        }
        switch (a.f531a[shareType.ordinal()]) {
            case 1:
                interfaceC3048a.mo12271u(1046576075);
                strM223057b = C71330i.m223057b(C9219R.string.share_action_copy_link, interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
                break;
            case 2:
                interfaceC3048a.mo12271u(1046578634);
                strM223057b = C71330i.m223057b(C9219R.string.share_action_whatsapp, interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
                break;
            case 3:
                interfaceC3048a.mo12271u(1046581492);
                strM223057b = C71330i.m223057b(C9219R.string.share_action_facebook_messenger, interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
                break;
            case 4:
                interfaceC3048a.mo12271u(1046584231);
                strM223057b = C71330i.m223057b(C9219R.string.share_action_email, interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
                break;
            case 5:
                interfaceC3048a.mo12271u(1046586501);
                strM223057b = C71330i.m223057b(C9219R.string.share_action_sms, interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
                break;
            case 6:
                interfaceC3048a.mo12271u(1046588742);
                strM223057b = C71330i.m223057b(C9219R.string.share_action_more, interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
                break;
            default:
                interfaceC3048a.mo12271u(1046575170);
                interfaceC3048a.mo12262r();
                throw new NoWhenBranchMatchedException();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return strM223057b;
    }

    /* renamed from: b */
    public static final Intent m327b(@NotNull EnumC0110d shareType, @NotNull String body, String str, Uri uri) {
        Intrinsics.checkNotNullParameter(shareType, "shareType");
        Intrinsics.checkNotNullParameter(body, "body");
        Intent intentM320i = null;
        switch (a.f531a[shareType.ordinal()]) {
            case 1:
                break;
            case 2:
                intentM320i = C0107a.m320i(body, null, 2, null);
                break;
            case 3:
                intentM320i = C0107a.m314c(body, null, 2, null);
                break;
            case 4:
                intentM320i = C0107a.m312a(body, str);
                break;
            case 5:
                intentM320i = C0107a.m318g(body, null, 2, null);
                break;
            case 6:
                intentM320i = C0107a.m316e(body, null, 2, null);
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        if (intentM320i != null && uri != null) {
            intentM320i.putExtra("android.intent.extra.STREAM", uri);
            intentM320i.setType("image/*");
        }
        return intentM320i;
    }

    /* renamed from: c */
    public static /* synthetic */ Intent m328c(EnumC0110d enumC0110d, String str, String str2, Uri uri, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            str2 = null;
        }
        if ((i14 & 8) != 0) {
            uri = null;
        }
        return m327b(enumC0110d, str, str2, uri);
    }

    /* renamed from: d */
    public static final String m329d(@NotNull EnumC0110d shareType, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(shareType, "shareType");
        interfaceC3048a.mo12271u(-1900527051);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1900527051, i14, -1, "com.eg.shareduicomponents.egsharesheet.constants.getPackageName (Shares.kt:56)");
        }
        String defaultSmsPackage = shareType == EnumC0110d.f527h ? Telephony.Sms.getDefaultSmsPackage((Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g())) : shareType == EnumC0110d.f524e ? EnumC0108b.f516e.getCom.expedia.bookings.utils.Constants.SERVICE_PACKAGES java.lang.String() : shareType == EnumC0110d.f525f ? EnumC0108b.f517f.getCom.expedia.bookings.utils.Constants.SERVICE_PACKAGES java.lang.String() : null;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return defaultSmsPackage;
    }

    @NotNull
    /* renamed from: e */
    public static final AbstractC0109c m330e(@NotNull EnumC0110d shareType, InterfaceC3048a interfaceC3048a, int i14) {
        AbstractC0109c bitmap;
        Intrinsics.checkNotNullParameter(shareType, "shareType");
        interfaceC3048a.mo12271u(913959860);
        if (C3049b.m12463J()) {
            C3049b.m12472S(913959860, i14, -1, "com.eg.shareduicomponents.egsharesheet.constants.getResourceId (Shares.kt:32)");
        }
        if (shareType == EnumC0110d.f523d) {
            bitmap = new AbstractC0109c.IntResource(C18515R.drawable.icon__link);
        } else if (shareType == EnumC0110d.f526g) {
            bitmap = new AbstractC0109c.IntResource(C18515R.drawable.icon__email);
        } else if (shareType == EnumC0110d.f528i) {
            bitmap = new AbstractC0109c.IntResource(C18515R.drawable.icon__more_horiz);
        } else {
            if (shareType != EnumC0110d.f527h && shareType != EnumC0110d.f525f && shareType != EnumC0110d.f524e) {
                throw new NoWhenBranchMatchedException();
            }
            String strM329d = m329d(shareType, interfaceC3048a, i14 & 14);
            bitmap = new AbstractC0109c.Bitmap(strM329d == null ? null : m332g(strM329d, interfaceC3048a, 0));
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return bitmap;
    }

    /* renamed from: f */
    public static final void m331f(@NotNull EnumC0110d shareType, @NotNull C5856a productData, @NotNull Context context, @NotNull C21024h<Intent, ActivityResult> launcher, @NotNull InterfaceC3438a1 clipboardManager) {
        Intrinsics.checkNotNullParameter(shareType, "shareType");
        Intrinsics.checkNotNullParameter(productData, "productData");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        Intrinsics.checkNotNullParameter(clipboardManager, "clipboardManager");
        if (a.f531a[shareType.ordinal()] == 1) {
            clipboardManager.mo14889c(new C81400d(productData.getShareBody(), null, null, 6, null));
            return;
        }
        PackageManager packageManager = context.getPackageManager();
        Intent intentM327b = m327b(shareType, productData.getShareBody(), productData.getTitle(), productData.getFileUri());
        if ((intentM327b != null ? intentM327b.resolveActivity(packageManager) : null) != null) {
            launcher.m77483a(intentM327b);
        } else {
            System.out.println((Object) "Error -> NOT INSTALLED");
        }
    }

    @NotNull
    /* renamed from: g */
    public static final InterfaceC3155b1 m332g(@NotNull String packageName, InterfaceC3048a interfaceC3048a, int i14) throws PackageManager.NameNotFoundException {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        interfaceC3048a.mo12271u(-1094041154);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1094041154, i14, -1, "com.eg.shareduicomponents.egsharesheet.constants.imageForPackage (Shares.kt:118)");
        }
        PackageManager packageManager = ((Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g())).getPackageManager();
        Intrinsics.checkNotNullExpressionValue(packageManager, "getPackageManager(...)");
        Drawable applicationIcon = packageManager.getApplicationIcon(packageName);
        Intrinsics.checkNotNullExpressionValue(applicationIcon, "getApplicationIcon(...)");
        C18518c c18518c = C18518c.f60317a;
        int i15 = C18518c.f60318b;
        InterfaceC3155b1 interfaceC3155b1M13343c = C3177h.m13343c(C21210b.m62348b(applicationIcon, (int) C20502s.m59797d(c18518c.m48444q4(interfaceC3048a, i15), null, interfaceC3048a, 0, 1), (int) C20502s.m59797d(c18518c.m48444q4(interfaceC3048a, i15), null, interfaceC3048a, 0, 1), null, 4, null));
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC3155b1M13343c;
    }

    /* renamed from: h */
    public static final boolean m333h(@NotNull EnumC0110d shareType, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(shareType, "shareType");
        interfaceC3048a.mo12271u(-278381817);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-278381817, i14, -1, "com.eg.shareduicomponents.egsharesheet.constants.isShareAvailable (Shares.kt:107)");
        }
        PackageManager packageManager = ((Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g())).getPackageManager();
        Intent intentM328c = m328c(shareType, "", null, null, 12, null);
        boolean z14 = true;
        if (a.f531a[shareType.ordinal()] != 1) {
            if ((intentM328c != null ? intentM328c.resolveActivity(packageManager) : null) == null) {
                z14 = false;
            }
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return z14;
    }
}
