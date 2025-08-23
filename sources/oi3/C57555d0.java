package oi3;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.expedia.bookings.growth.utils.ShareScreenshotImpl;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.facebook.C18749v;
import com.facebook.FacebookException;
import com.facebook.FacebookOperationCanceledException;
import com.facebook.login.EnumC18672d;
import com.facebook.login.EnumC18694z;
import com.salesforce.marketingcloud.storage.InterfaceC20301b;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.C41063f;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.C41405k;
import org.jetbrains.annotations.NotNull;
import ti3.C72602a;

/* compiled from: NativeProtocol.kt */
@Metadata(m122959d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u001e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001:\u0007teh\u000b\b\u0006bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\b\u0010\u0007J!\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ-\u0010\u0012\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005H\u0007¢\u0006\u0004\b\u0012\u0010\u0013J-\u0010\u0014\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005H\u0007¢\u0006\u0004\b\u0014\u0010\u0013J\u0083\u0001\u0010$\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\n2\u000e\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00162\u0006\u0010\u0018\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\n2\b\u0010 \u001a\u0004\u0018\u00010\n2\u0006\u0010!\u001a\u00020\u00192\u0006\u0010\"\u001a\u00020\u00192\u0006\u0010#\u001a\u00020\u0019H\u0007¢\u0006\u0004\b$\u0010%J©\u0001\u0010,\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\n2\u000e\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00162\u0006\u0010\u0018\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\n2\u0006\u0010&\u001a\u00020\u00192\b\u0010 \u001a\u0004\u0018\u00010\n2\u0006\u0010!\u001a\u00020\u00192\u0006\u0010(\u001a\u00020'2\u0006\u0010\"\u001a\u00020\u00192\u0006\u0010#\u001a\u00020\u00192\b\u0010)\u001a\u0004\u0018\u00010\n2\b\u0010*\u001a\u0004\u0018\u00010\n2\b\u0010+\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b,\u0010-J±\u0001\u0010.\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0015\u001a\u00020\n2\u000e\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00162\u0006\u0010\u0018\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\n2\u0006\u0010&\u001a\u00020\u00192\b\u0010 \u001a\u0004\u0018\u00010\n2\u0006\u0010!\u001a\u00020\u00192\u0006\u0010\"\u001a\u00020\u00192\u0006\u0010#\u001a\u00020\u00192\b\u0010)\u001a\u0004\u0018\u00010\n2\b\u0010*\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\nH\u0007¢\u0006\u0004\b.\u0010/J\u000f\u00101\u001a\u000200H\u0007¢\u0006\u0004\b1\u00102J\u0017\u00104\u001a\u00020\u00192\u0006\u00103\u001a\u000200H\u0007¢\u0006\u0004\b4\u00105J-\u0010;\u001a\u0004\u0018\u00010\u000f2\u0006\u00106\u001a\u00020\u000f2\b\u00108\u001a\u0004\u0018\u0001072\b\u0010:\u001a\u0004\u0018\u000109H\u0007¢\u0006\u0004\b;\u0010<J\u0019\u0010=\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b=\u0010>J\u0017\u0010?\u001a\u0002002\u0006\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b?\u0010@J\u001b\u0010B\u001a\u0004\u0018\u00010A2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0007¢\u0006\u0004\bB\u0010CJ\u0019\u0010D\u001a\u0004\u0018\u0001072\u0006\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\bD\u0010EJ\u0019\u0010F\u001a\u0004\u0018\u0001072\u0006\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\bF\u0010EJ\u0017\u0010H\u001a\u00020\u00192\u0006\u0010G\u001a\u00020\u000fH\u0007¢\u0006\u0004\bH\u0010IJ\u001b\u0010K\u001a\u0004\u0018\u0001092\b\u0010J\u001a\u0004\u0018\u000107H\u0007¢\u0006\u0004\bK\u0010LJ\u001b\u0010M\u001a\u0004\u0018\u0001072\b\u0010\b\u001a\u0004\u0018\u000109H\u0007¢\u0006\u0004\bM\u0010NJ\u0017\u0010P\u001a\u0002002\u0006\u0010O\u001a\u000200H\u0007¢\u0006\u0004\bP\u0010QJ'\u0010V\u001a\u00020U2\u000e\u0010R\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0006\u0010T\u001a\u00020SH\u0002¢\u0006\u0004\bV\u0010WJ\u000f\u0010Y\u001a\u00020XH\u0007¢\u0006\u0004\bY\u0010\u0003J\u001d\u0010[\u001a\b\u0012\u0004\u0012\u0002000Z2\u0006\u0010\u0011\u001a\u00020\u0005H\u0002¢\u0006\u0004\b[\u0010\\J/\u0010_\u001a\u0002002\u000e\u0010]\u001a\n\u0012\u0004\u0012\u000200\u0018\u00010Z2\u0006\u0010^\u001a\u0002002\u0006\u0010T\u001a\u00020SH\u0007¢\u0006\u0004\b_\u0010`J\u0017\u0010b\u001a\u00020a2\u0006\u0010\u0011\u001a\u00020\u0005H\u0002¢\u0006\u0004\bb\u0010cR\u001c\u0010g\u001a\n d*\u0004\u0018\u00010\n0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010fR\u001a\u0010j\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010iR\u001a\u0010k\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010iR&\u0010m\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010lR\u0014\u0010p\u001a\u00020n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010oR\u001a\u0010s\u001a\b\u0012\u0004\u0012\u0002000q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010r¨\u0006u"}, m122960d2 = {"Loi3/d0;", "", "<init>", "()V", "", "Loi3/d0$e;", PhoneLaunchActivity.TAG, "()Ljava/util/List;", "e", "", "", "d", "()Ljava/util/Map;", "Landroid/content/Context;", "context", "Landroid/content/Intent;", CancelUrlParams.intent, "appInfo", "B", "(Landroid/content/Context;Landroid/content/Intent;Loi3/d0$e;)Landroid/content/Intent;", "C", "applicationId", "", "permissions", "e2e", "", "isRerequest", "isForPublish", "Lcom/facebook/login/d;", "defaultAudience", "clientState", "authType", "messengerPageId", "resetMessengerState", "isFamilyLogin", "shouldSkipAccountDedupe", "j", "(Landroid/content/Context;Ljava/lang/String;Ljava/util/Collection;Ljava/lang/String;ZZLcom/facebook/login/d;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZ)Landroid/content/Intent;", "ignoreAppSwitchToLoggedOut", "Lcom/facebook/login/z;", "targetApp", "nonce", "codeChallenge", "codeChallengeMethod", "k", "(Loi3/d0$e;Ljava/lang/String;Ljava/util/Collection;Ljava/lang/String;ZLcom/facebook/login/d;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;ZLcom/facebook/login/z;ZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;", "n", "(Landroid/content/Context;Ljava/lang/String;Ljava/util/Collection;Ljava/lang/String;ZZLcom/facebook/login/d;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;ZZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/List;", "", "u", "()I", "version", "y", "(I)Z", "requestIntent", "Landroid/os/Bundle;", "results", "Lcom/facebook/FacebookException;", "error", "m", "(Landroid/content/Intent;Landroid/os/Bundle;Lcom/facebook/FacebookException;)Landroid/content/Intent;", "l", "(Landroid/content/Context;)Landroid/content/Intent;", "w", "(Landroid/content/Intent;)I", "Ljava/util/UUID;", "q", "(Landroid/content/Intent;)Ljava/util/UUID;", "p", "(Landroid/content/Intent;)Landroid/os/Bundle;", Defaults.ABLY_VERSION_PARAM, "resultIntent", "x", "(Landroid/content/Intent;)Z", "errorData", "r", "(Landroid/os/Bundle;)Lcom/facebook/FacebookException;", "i", "(Lcom/facebook/FacebookException;)Landroid/os/Bundle;", "minimumVersion", "t", "(I)I", "appInfoList", "", "versionSpec", "Loi3/d0$f;", "s", "(Ljava/util/List;[I)Loi3/d0$f;", "", "z", "Ljava/util/TreeSet;", "o", "(Loi3/d0$e;)Ljava/util/TreeSet;", "allAvailableFacebookAppVersions", "latestSdkVersion", "h", "(Ljava/util/TreeSet;I[I)I", "Landroid/net/Uri;", "g", "(Loi3/d0$e;)Landroid/net/Uri;", "kotlin.jvm.PlatformType", "b", "Ljava/lang/String;", "TAG", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/List;", "facebookAppInfoList", "effectCameraAppInfoList", "Ljava/util/Map;", "actionToAppInfoMap", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "protocolVersionsAsyncUpdating", "", "[Ljava/lang/Integer;", "KNOWN_PROTOCOL_VERSIONS", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: oi3.d0 */
/* loaded from: classes8.dex */
public final class C57555d0 {

    /* renamed from: a */
    @NotNull
    public static final C57555d0 f228766a;

    /* renamed from: b, reason: from kotlin metadata */
    public static final String TAG;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<e> facebookAppInfoList;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<e> effectCameraAppInfoList;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Map<String, List<e>> actionToAppInfoMap;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final AtomicBoolean protocolVersionsAsyncUpdating;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final Integer[] KNOWN_PROTOCOL_VERSIONS;

    /* compiled from: NativeProtocol.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Loi3/d0$a;", "Loi3/d0$e;", "<init>", "()V", "", "g", "()Ljava/lang/Void;", "", "d", "()Ljava/lang/String;", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: oi3.d0$a */
    public static final class a extends e {
        @Override // oi3.C57555d0.e
        /* renamed from: c */
        public /* bridge */ /* synthetic */ String mo179840c() {
            return (String) m179842g();
        }

        @Override // oi3.C57555d0.e
        @NotNull
        /* renamed from: d */
        public String mo179841d() {
            return "com.facebook.arstudio.player";
        }

        /* renamed from: g */
        public Void m179842g() {
            return null;
        }
    }

    /* compiled from: NativeProtocol.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\u0006¨\u0006\t"}, m122960d2 = {"Loi3/d0$b;", "Loi3/d0$e;", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/lang/String;", "d", "e", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: oi3.d0$b */
    public static final class b extends e {
        @Override // oi3.C57555d0.e
        @NotNull
        /* renamed from: c */
        public String mo179840c() {
            return "com.instagram.platform.AppAuthorizeActivity";
        }

        @Override // oi3.C57555d0.e
        @NotNull
        /* renamed from: d */
        public String mo179841d() {
            return "com.instagram.android";
        }

        @Override // oi3.C57555d0.e
        @NotNull
        /* renamed from: e */
        public String mo179843e() {
            return "token,signed_request,graph_domain,granted_scopes";
        }
    }

    /* compiled from: NativeProtocol.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Loi3/d0$c;", "Loi3/d0$e;", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/lang/String;", "d", "", PhoneLaunchActivity.TAG, "", "g", "()Z", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: oi3.d0$c */
    public static final class c extends e {
        @Override // oi3.C57555d0.e
        @NotNull
        /* renamed from: c */
        public String mo179840c() {
            return "com.facebook.katana.ProxyAuth";
        }

        @Override // oi3.C57555d0.e
        @NotNull
        /* renamed from: d */
        public String mo179841d() {
            return "com.facebook.katana";
        }

        @Override // oi3.C57555d0.e
        /* renamed from: f */
        public void mo179844f() {
            if (m179845g()) {
                Log.w(C57555d0.m179816c(), "Apps that target Android API 30+ (Android 11+) cannot call Facebook native apps unless the package visibility needs are declared. Please follow https://developers.facebook.com/docs/android/troubleshooting/#faq_267321845055988 to make the declaration.");
            }
        }

        /* renamed from: g */
        public final boolean m179845g() {
            return C18749v.m49442l().getApplicationInfo().targetSdkVersion >= 30;
        }
    }

    /* compiled from: NativeProtocol.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Loi3/d0$d;", "Loi3/d0$e;", "<init>", "()V", "", "g", "()Ljava/lang/Void;", "", "d", "()Ljava/lang/String;", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: oi3.d0$d */
    public static final class d extends e {
        @Override // oi3.C57555d0.e
        /* renamed from: c */
        public /* bridge */ /* synthetic */ String mo179840c() {
            return (String) m179846g();
        }

        @Override // oi3.C57555d0.e
        @NotNull
        /* renamed from: d */
        public String mo179841d() {
            return ShareScreenshotImpl.MESSENGER_PACKAGE_NAME;
        }

        /* renamed from: g */
        public Void m179846g() {
            return null;
        }
    }

    /* compiled from: NativeProtocol.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u0000 \u000e2\u00020\u0001:\u0001\u0006B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R(\u0010\n\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR$\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u000b8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Loi3/d0$f;", "", "<init>", "()V", "Loi3/d0$e;", "<set-?>", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Loi3/d0$e;", "getAppInfo", "()Loi3/d0$e;", "appInfo", "", "b", "I", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()I", "protocolVersion", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: oi3.d0$f */
    public static final class f {

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata */
        public e appInfo;

        /* renamed from: b, reason: from kotlin metadata */
        public int protocolVersion;

        /* compiled from: NativeProtocol.kt */
        @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Loi3/d0$f$a;", "", "<init>", "()V", "Loi3/d0$e;", "nativeAppInfo", "", "protocolVersion", "Loi3/d0$f;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Loi3/d0$e;I)Loi3/d0$f;", "b", "()Loi3/d0$f;", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
        /* renamed from: oi3.d0$f$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final f m179852a(e nativeAppInfo, int protocolVersion) {
                f fVar = new f(null);
                fVar.appInfo = nativeAppInfo;
                fVar.protocolVersion = protocolVersion;
                return fVar;
            }

            @JvmStatic
            @NotNull
            /* renamed from: b */
            public final f m179853b() {
                f fVar = new f(null);
                fVar.protocolVersion = -1;
                return fVar;
            }

            public Companion() {
            }
        }

        public /* synthetic */ f(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: c, reason: from getter */
        public final int getProtocolVersion() {
            return this.protocolVersion;
        }

        public f() {
        }
    }

    /* compiled from: NativeProtocol.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, m122960d2 = {"Loi3/d0$g;", "Loi3/d0$e;", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/lang/String;", "d", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: oi3.d0$g */
    public static final class g extends e {
        @Override // oi3.C57555d0.e
        @NotNull
        /* renamed from: c */
        public String mo179840c() {
            return "com.facebook.katana.ProxyAuth";
        }

        @Override // oi3.C57555d0.e
        @NotNull
        /* renamed from: d */
        public String mo179841d() {
            return "com.facebook.wakizashi";
        }
    }

    static {
        C57555d0 c57555d0 = new C57555d0();
        f228766a = c57555d0;
        TAG = C57555d0.class.getName();
        facebookAppInfoList = c57555d0.m179835f();
        effectCameraAppInfoList = c57555d0.m179834e();
        actionToAppInfoMap = c57555d0.m179833d();
        protocolVersionsAsyncUpdating = new AtomicBoolean(false);
        KNOWN_PROTOCOL_VERSIONS = new Integer[]{20210906, 20171115, 20170417, 20170411, 20170213, 20161017, 20160327, 20150702, 20150401, 20141218, 20141107, 20141028, 20141001, 20140701, 20140324, 20140313, 20140204, 20131107, 20131024, 20130618, 20130502, 20121101};
    }

    /* renamed from: A */
    public static final void m179811A() {
        if (C72602a.m228783d(C57555d0.class)) {
            return;
        }
        try {
            try {
                Iterator<e> it = facebookAppInfoList.iterator();
                while (it.hasNext()) {
                    it.next().m179847a(true);
                }
            } finally {
                protocolVersionsAsyncUpdating.set(false);
            }
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C57555d0.class);
        }
    }

    @JvmStatic
    /* renamed from: B */
    public static final Intent m179812B(@NotNull Context context, Intent intent, e appInfo) {
        ResolveInfo resolveInfoResolveActivity;
        if (C72602a.m228783d(C57555d0.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(context, "context");
            if (intent == null || (resolveInfoResolveActivity = context.getPackageManager().resolveActivity(intent, 0)) == null) {
                return null;
            }
            C57566j c57566j = C57566j.f228814a;
            String str = resolveInfoResolveActivity.activityInfo.packageName;
            Intrinsics.checkNotNullExpressionValue(str, "resolveInfo.activityInfo.packageName");
            if (C57566j.m179897a(context, str)) {
                return intent;
            }
            return null;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C57555d0.class);
            return null;
        }
    }

    @JvmStatic
    /* renamed from: C */
    public static final Intent m179813C(@NotNull Context context, Intent intent, e appInfo) {
        ResolveInfo resolveInfoResolveService;
        if (C72602a.m228783d(C57555d0.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(context, "context");
            if (intent == null || (resolveInfoResolveService = context.getPackageManager().resolveService(intent, 0)) == null) {
                return null;
            }
            C57566j c57566j = C57566j.f228814a;
            String str = resolveInfoResolveService.serviceInfo.packageName;
            Intrinsics.checkNotNullExpressionValue(str, "resolveInfo.serviceInfo.packageName");
            if (C57566j.m179897a(context, str)) {
                return intent;
            }
            return null;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C57555d0.class);
            return null;
        }
    }

    /* renamed from: b */
    public static final /* synthetic */ TreeSet m179815b(C57555d0 c57555d0, e eVar) {
        if (C72602a.m228783d(C57555d0.class)) {
            return null;
        }
        try {
            return c57555d0.m179838o(eVar);
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C57555d0.class);
            return null;
        }
    }

    /* renamed from: c */
    public static final /* synthetic */ String m179816c() {
        if (C72602a.m228783d(C57555d0.class)) {
            return null;
        }
        try {
            return TAG;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C57555d0.class);
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0050, code lost:
    
        if ((r3 % 2) != 0) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0056, code lost:
    
        return java.lang.Math.min(r4, r9);
     */
    @kotlin.jvm.JvmStatic
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final int m179817h(java.util.TreeSet<java.lang.Integer> r8, int r9, @org.jetbrains.annotations.NotNull int[] r10) {
        /*
            java.lang.Class<oi3.d0> r0 = oi3.C57555d0.class
            boolean r1 = ti3.C72602a.m228783d(r0)
            r2 = 0
            if (r1 == 0) goto La
            return r2
        La:
            java.lang.String r1 = "versionSpec"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r1)     // Catch: java.lang.Throwable -> L41
            r1 = -1
            if (r8 != 0) goto L13
            return r1
        L13:
            int r3 = r10.length     // Catch: java.lang.Throwable -> L41
            int r3 = r3 + (-1)
            java.util.Iterator r8 = r8.descendingIterator()     // Catch: java.lang.Throwable -> L41
            r4 = r1
        L1b:
            boolean r5 = r8.hasNext()     // Catch: java.lang.Throwable -> L41
            if (r5 == 0) goto L57
            java.lang.Object r5 = r8.next()     // Catch: java.lang.Throwable -> L41
            java.lang.Integer r5 = (java.lang.Integer) r5     // Catch: java.lang.Throwable -> L41
            java.lang.String r6 = "fbAppVersion"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r6)     // Catch: java.lang.Throwable -> L41
            int r6 = r5.intValue()     // Catch: java.lang.Throwable -> L41
            int r4 = java.lang.Math.max(r4, r6)     // Catch: java.lang.Throwable -> L41
        L34:
            if (r3 < 0) goto L43
            r6 = r10[r3]     // Catch: java.lang.Throwable -> L41
            int r7 = r5.intValue()     // Catch: java.lang.Throwable -> L41
            if (r6 <= r7) goto L43
            int r3 = r3 + (-1)
            goto L34
        L41:
            r8 = move-exception
            goto L58
        L43:
            if (r3 >= 0) goto L46
            return r1
        L46:
            r6 = r10[r3]     // Catch: java.lang.Throwable -> L41
            int r5 = r5.intValue()     // Catch: java.lang.Throwable -> L41
            if (r6 != r5) goto L1b
            int r3 = r3 % 2
            if (r3 != 0) goto L57
            int r8 = java.lang.Math.min(r4, r9)     // Catch: java.lang.Throwable -> L41
            return r8
        L57:
            return r1
        L58:
            ti3.C72602a.m228781b(r8, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: oi3.C57555d0.m179817h(java.util.TreeSet, int, int[]):int");
    }

    @JvmStatic
    /* renamed from: i */
    public static final Bundle m179818i(FacebookException e14) {
        if (C72602a.m228783d(C57555d0.class) || e14 == null) {
            return null;
        }
        try {
            Bundle bundle = new Bundle();
            bundle.putString("error_description", e14.toString());
            if (!(e14 instanceof FacebookOperationCanceledException)) {
                return bundle;
            }
            bundle.putString("error_type", "UserCanceled");
            return bundle;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C57555d0.class);
            return null;
        }
    }

    @JvmStatic
    /* renamed from: j */
    public static final Intent m179819j(@NotNull Context context, @NotNull String applicationId, @NotNull Collection<String> permissions, @NotNull String e2e, boolean isRerequest, boolean isForPublish, @NotNull EnumC18672d defaultAudience, @NotNull String clientState, @NotNull String authType, String messengerPageId, boolean resetMessengerState, boolean isFamilyLogin, boolean shouldSkipAccountDedupe) {
        if (C72602a.m228783d(C57555d0.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(applicationId, "applicationId");
            Intrinsics.checkNotNullParameter(permissions, "permissions");
            Intrinsics.checkNotNullParameter(e2e, "e2e");
            Intrinsics.checkNotNullParameter(defaultAudience, "defaultAudience");
            Intrinsics.checkNotNullParameter(clientState, "clientState");
            Intrinsics.checkNotNullParameter(authType, "authType");
            b bVar = new b();
            return m179812B(context, f228766a.m179837k(bVar, applicationId, permissions, e2e, isForPublish, defaultAudience, clientState, authType, false, messengerPageId, resetMessengerState, EnumC18694z.INSTAGRAM, isFamilyLogin, shouldSkipAccountDedupe, "", null, null), bVar);
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C57555d0.class);
            return null;
        }
    }

    @JvmStatic
    /* renamed from: l */
    public static final Intent m179820l(@NotNull Context context) {
        if (C72602a.m228783d(C57555d0.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(context, "context");
            for (e eVar : facebookAppInfoList) {
                Intent intentM179813C = m179813C(context, new Intent("com.facebook.platform.PLATFORM_SERVICE").setPackage(eVar.mo179841d()).addCategory("android.intent.category.DEFAULT"), eVar);
                if (intentM179813C != null) {
                    return intentM179813C;
                }
            }
            return null;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C57555d0.class);
            return null;
        }
    }

    @JvmStatic
    /* renamed from: m */
    public static final Intent m179821m(@NotNull Intent requestIntent, Bundle results, FacebookException error) {
        if (C72602a.m228783d(C57555d0.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(requestIntent, "requestIntent");
            UUID uuidM179824q = m179824q(requestIntent);
            if (uuidM179824q == null) {
                return null;
            }
            Intent intent = new Intent();
            intent.putExtra("com.facebook.platform.protocol.PROTOCOL_VERSION", m179829w(requestIntent));
            Bundle bundle = new Bundle();
            bundle.putString("action_id", uuidM179824q.toString());
            if (error != null) {
                bundle.putBundle("error", m179818i(error));
            }
            intent.putExtra("com.facebook.platform.protocol.BRIDGE_ARGS", bundle);
            if (results != null) {
                intent.putExtra("com.facebook.platform.protocol.RESULT_ARGS", results);
            }
            return intent;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C57555d0.class);
            return null;
        }
    }

    @JvmStatic
    @NotNull
    /* renamed from: n */
    public static final List<Intent> m179822n(Context context, @NotNull String applicationId, @NotNull Collection<String> permissions, @NotNull String e2e, boolean isRerequest, boolean isForPublish, @NotNull EnumC18672d defaultAudience, @NotNull String clientState, @NotNull String authType, boolean ignoreAppSwitchToLoggedOut, String messengerPageId, boolean resetMessengerState, boolean isFamilyLogin, boolean shouldSkipAccountDedupe, String nonce, String codeChallenge, String codeChallengeMethod) {
        List<Intent> list;
        List<Intent> list2 = null;
        if (C72602a.m228783d(C57555d0.class)) {
            return null;
        }
        try {
            String applicationId2 = applicationId;
            Intrinsics.checkNotNullParameter(applicationId2, "applicationId");
            Collection<String> permissions2 = permissions;
            Intrinsics.checkNotNullParameter(permissions2, "permissions");
            String e2e2 = e2e;
            Intrinsics.checkNotNullParameter(e2e2, "e2e");
            EnumC18672d defaultAudience2 = defaultAudience;
            Intrinsics.checkNotNullParameter(defaultAudience2, "defaultAudience");
            String clientState2 = clientState;
            Intrinsics.checkNotNullParameter(clientState2, "clientState");
            String authType2 = authType;
            Intrinsics.checkNotNullParameter(authType2, "authType");
            List<e> list3 = facebookAppInfoList;
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list3.iterator();
            while (it.hasNext()) {
                ArrayList arrayList2 = arrayList;
                list = list2;
                try {
                    Intent intentM179837k = f228766a.m179837k((e) it.next(), applicationId2, permissions2, e2e2, isForPublish, defaultAudience2, clientState2, authType2, ignoreAppSwitchToLoggedOut, messengerPageId, resetMessengerState, EnumC18694z.FACEBOOK, isFamilyLogin, shouldSkipAccountDedupe, nonce, codeChallenge, codeChallengeMethod);
                    if (intentM179837k != null) {
                        arrayList2.add(intentM179837k);
                    }
                    applicationId2 = applicationId;
                    permissions2 = permissions;
                    e2e2 = e2e;
                    defaultAudience2 = defaultAudience;
                    clientState2 = clientState;
                    authType2 = authType;
                    arrayList = arrayList2;
                    list2 = list;
                } catch (Throwable th4) {
                    th = th4;
                    C72602a.m228781b(th, C57555d0.class);
                    return list;
                }
            }
            return arrayList;
        } catch (Throwable th5) {
            th = th5;
            list = list2;
        }
    }

    @JvmStatic
    /* renamed from: p */
    public static final Bundle m179823p(@NotNull Intent intent) {
        if (C72602a.m228783d(C57555d0.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(intent, "intent");
            if (m179831y(m179829w(intent))) {
                return intent.getBundleExtra("com.facebook.platform.protocol.BRIDGE_ARGS");
            }
            return null;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C57555d0.class);
            return null;
        }
    }

    @JvmStatic
    /* renamed from: q */
    public static final UUID m179824q(Intent intent) {
        String stringExtra;
        if (C72602a.m228783d(C57555d0.class) || intent == null) {
            return null;
        }
        try {
            if (m179831y(m179829w(intent))) {
                Bundle bundleExtra = intent.getBundleExtra("com.facebook.platform.protocol.BRIDGE_ARGS");
                stringExtra = bundleExtra != null ? bundleExtra.getString("action_id") : null;
            } else {
                stringExtra = intent.getStringExtra("com.facebook.platform.protocol.CALL_ID");
            }
            if (stringExtra != null) {
                try {
                    return UUID.fromString(stringExtra);
                } catch (IllegalArgumentException unused) {
                }
            }
            return null;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C57555d0.class);
            return null;
        }
    }

    @JvmStatic
    /* renamed from: r */
    public static final FacebookException m179825r(Bundle errorData) {
        if (C72602a.m228783d(C57555d0.class) || errorData == null) {
            return null;
        }
        try {
            String string = errorData.getString("error_type");
            if (string == null) {
                string = errorData.getString("com.facebook.platform.status.ERROR_TYPE");
            }
            String string2 = errorData.getString("error_description");
            if (string2 == null) {
                string2 = errorData.getString("com.facebook.platform.status.ERROR_DESCRIPTION");
            }
            return (string == null || !C41405k.m130398A(string, "UserCanceled", true)) ? new FacebookException(string2) : new FacebookOperationCanceledException(string2);
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C57555d0.class);
            return null;
        }
    }

    @JvmStatic
    /* renamed from: t */
    public static final int m179826t(int minimumVersion) {
        if (C72602a.m228783d(C57555d0.class)) {
            return 0;
        }
        try {
            return f228766a.m179839s(facebookAppInfoList, new int[]{minimumVersion}).getProtocolVersion();
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C57555d0.class);
            return 0;
        }
    }

    @JvmStatic
    /* renamed from: u */
    public static final int m179827u() {
        if (C72602a.m228783d(C57555d0.class)) {
            return 0;
        }
        try {
            return KNOWN_PROTOCOL_VERSIONS[0].intValue();
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C57555d0.class);
            return 0;
        }
    }

    @JvmStatic
    /* renamed from: v */
    public static final Bundle m179828v(@NotNull Intent intent) {
        if (C72602a.m228783d(C57555d0.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(intent, "intent");
            return !m179831y(m179829w(intent)) ? intent.getExtras() : intent.getBundleExtra("com.facebook.platform.protocol.METHOD_ARGS");
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C57555d0.class);
            return null;
        }
    }

    @JvmStatic
    /* renamed from: w */
    public static final int m179829w(@NotNull Intent intent) {
        if (C72602a.m228783d(C57555d0.class)) {
            return 0;
        }
        try {
            Intrinsics.checkNotNullParameter(intent, "intent");
            return intent.getIntExtra("com.facebook.platform.protocol.PROTOCOL_VERSION", 0);
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C57555d0.class);
            return 0;
        }
    }

    @JvmStatic
    /* renamed from: x */
    public static final boolean m179830x(@NotNull Intent resultIntent) {
        if (C72602a.m228783d(C57555d0.class)) {
            return false;
        }
        try {
            Intrinsics.checkNotNullParameter(resultIntent, "resultIntent");
            Bundle bundleM179823p = m179823p(resultIntent);
            Boolean boolValueOf = bundleM179823p == null ? null : Boolean.valueOf(bundleM179823p.containsKey("error"));
            return boolValueOf == null ? resultIntent.hasExtra("com.facebook.platform.status.ERROR_TYPE") : boolValueOf.booleanValue();
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C57555d0.class);
            return false;
        }
    }

    @JvmStatic
    /* renamed from: y */
    public static final boolean m179831y(int version) {
        if (C72602a.m228783d(C57555d0.class)) {
            return false;
        }
        try {
            return ArraysKt___ArraysKt.m123221O(KNOWN_PROTOCOL_VERSIONS, Integer.valueOf(version)) && version >= 20140701;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C57555d0.class);
            return false;
        }
    }

    @JvmStatic
    /* renamed from: z */
    public static final void m179832z() {
        if (C72602a.m228783d(C57555d0.class)) {
            return;
        }
        try {
            if (protocolVersionsAsyncUpdating.compareAndSet(false, true)) {
                C18749v.m49450t().execute(new Runnable() { // from class: oi3.c0
                    @Override // java.lang.Runnable
                    public final void run() {
                        C57555d0.m179811A();
                    }
                });
            }
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C57555d0.class);
        }
    }

    /* renamed from: d */
    public final Map<String, List<e>> m179833d() {
        if (C72602a.m228783d(this)) {
            return null;
        }
        try {
            HashMap map = new HashMap();
            ArrayList arrayList = new ArrayList();
            arrayList.add(new d());
            List<e> list = facebookAppInfoList;
            map.put("com.facebook.platform.action.request.OGACTIONPUBLISH_DIALOG", list);
            map.put("com.facebook.platform.action.request.FEED_DIALOG", list);
            map.put("com.facebook.platform.action.request.LIKE_DIALOG", list);
            map.put("com.facebook.platform.action.request.APPINVITES_DIALOG", list);
            map.put("com.facebook.platform.action.request.MESSAGE_DIALOG", arrayList);
            map.put("com.facebook.platform.action.request.OGMESSAGEPUBLISH_DIALOG", arrayList);
            map.put("com.facebook.platform.action.request.CAMERA_EFFECT", effectCameraAppInfoList);
            map.put("com.facebook.platform.action.request.SHARE_STORY", list);
            return map;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
            return null;
        }
    }

    /* renamed from: e */
    public final List<e> m179834e() {
        if (C72602a.m228783d(this)) {
            return null;
        }
        try {
            ArrayList arrayListM123521h = C41063f.m123521h(new a());
            arrayListM123521h.addAll(m179835f());
            return arrayListM123521h;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
            return null;
        }
    }

    /* renamed from: f */
    public final List<e> m179835f() {
        if (C72602a.m228783d(this)) {
            return null;
        }
        try {
            return C41063f.m123521h(new c(), new g());
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
            return null;
        }
    }

    /* renamed from: g */
    public final Uri m179836g(e appInfo) {
        if (C72602a.m228783d(this)) {
            return null;
        }
        try {
            Uri uri = Uri.parse("content://" + appInfo.mo179841d() + ".provider.PlatformProvider/versions");
            Intrinsics.checkNotNullExpressionValue(uri, "parse(CONTENT_SCHEME + appInfo.getPackage() + PLATFORM_PROVIDER_VERSIONS)");
            return uri;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
            return null;
        }
    }

    /* renamed from: k */
    public final Intent m179837k(e appInfo, String applicationId, Collection<String> permissions, String e2e, boolean isForPublish, EnumC18672d defaultAudience, String clientState, String authType, boolean ignoreAppSwitchToLoggedOut, String messengerPageId, boolean resetMessengerState, EnumC18694z targetApp, boolean isFamilyLogin, boolean shouldSkipAccountDedupe, String nonce, String codeChallenge, String codeChallengeMethod) {
        if (C72602a.m228783d(this)) {
            return null;
        }
        try {
            String strMo179840c = appInfo.mo179840c();
            if (strMo179840c == null) {
                return null;
            }
            Intent intentPutExtra = new Intent().setClassName(appInfo.mo179841d(), strMo179840c).putExtra("client_id", applicationId);
            Intrinsics.checkNotNullExpressionValue(intentPutExtra, "Intent()\n            .setClassName(appInfo.getPackage(), activityName)\n            .putExtra(FACEBOOK_PROXY_AUTH_APP_ID_KEY, applicationId)");
            intentPutExtra.putExtra("facebook_sdk_version", C18749v.m49410B());
            if (!C57569k0.m179919Y(permissions)) {
                intentPutExtra.putExtra("scope", TextUtils.join(",", permissions));
            }
            if (!C57569k0.m179918X(e2e)) {
                intentPutExtra.putExtra("e2e", e2e);
            }
            intentPutExtra.putExtra("state", clientState);
            intentPutExtra.putExtra("response_type", appInfo.mo179843e());
            intentPutExtra.putExtra("nonce", nonce);
            intentPutExtra.putExtra("return_scopes", InterfaceC20301b.a.f69438p);
            if (isForPublish) {
                intentPutExtra.putExtra("default_audience", defaultAudience.getNativeProtocolAudience());
            }
            intentPutExtra.putExtra("legacy_override", C18749v.m49453w());
            intentPutExtra.putExtra("auth_type", authType);
            if (ignoreAppSwitchToLoggedOut) {
                intentPutExtra.putExtra("fail_on_logged_out", true);
            }
            intentPutExtra.putExtra("messenger_page_id", messengerPageId);
            intentPutExtra.putExtra("reset_messenger_state", resetMessengerState);
            if (isFamilyLogin) {
                intentPutExtra.putExtra("fx_app", targetApp.getTargetApp());
            }
            if (shouldSkipAccountDedupe) {
                intentPutExtra.putExtra("skip_dedupe", true);
            }
            return intentPutExtra;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0083 A[Catch: all -> 0x0087, TRY_ENTER, TryCatch #3 {all -> 0x0087, blocks: (B:5:0x000c, B:42:0x0090, B:41:0x008d, B:35:0x0083), top: B:45:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x008d A[Catch: all -> 0x0087, TryCatch #3 {all -> 0x0087, blocks: (B:5:0x000c, B:42:0x0090, B:41:0x008d, B:35:0x0083), top: B:45:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0064 A[EXC_TOP_SPLITTER, LOOP:0: B:49:0x0064->B:28:0x006a, LOOP_START, SYNTHETIC] */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.TreeSet<java.lang.Integer> m179838o(oi3.C57555d0.e r13) {
        /*
            r12 = this;
            java.lang.String r1 = "version"
            java.lang.String r2 = "Failed to query content resolver."
            boolean r0 = ti3.C72602a.m228783d(r12)
            r3 = 0
            if (r0 == 0) goto Lc
            return r3
        Lc:
            java.util.TreeSet r4 = new java.util.TreeSet     // Catch: java.lang.Throwable -> L87
            r4.<init>()     // Catch: java.lang.Throwable -> L87
            android.content.Context r0 = com.facebook.C18749v.m49442l()     // Catch: java.lang.Throwable -> L87
            android.content.ContentResolver r5 = r0.getContentResolver()     // Catch: java.lang.Throwable -> L87
            java.lang.String[] r7 = new java.lang.String[]{r1}     // Catch: java.lang.Throwable -> L87
            android.net.Uri r6 = r12.m179836g(r13)     // Catch: java.lang.Throwable -> L87
            android.content.Context r0 = com.facebook.C18749v.m49442l()     // Catch: java.lang.Throwable -> L39
            android.content.pm.PackageManager r0 = r0.getPackageManager()     // Catch: java.lang.Throwable -> L39
            java.lang.String r13 = r13.mo179841d()     // Catch: java.lang.Throwable -> L39
            java.lang.String r8 = ".provider.PlatformProvider"
            java.lang.String r13 = kotlin.jvm.internal.Intrinsics.m123821p(r13, r8)     // Catch: java.lang.Throwable -> L39
            r8 = 0
            android.content.pm.ProviderInfo r13 = r0.resolveContentProvider(r13, r8)     // Catch: java.lang.Throwable -> L39 java.lang.RuntimeException -> L3d
            goto L45
        L39:
            r0 = move-exception
            r13 = r0
            r0 = r3
            goto L8a
        L3d:
            r0 = move-exception
            r13 = r0
            java.lang.String r0 = oi3.C57555d0.TAG     // Catch: java.lang.Throwable -> L39
            android.util.Log.e(r0, r2, r13)     // Catch: java.lang.Throwable -> L39
            r13 = r3
        L45:
            if (r13 == 0) goto L7f
            r9 = 0
            r10 = 0
            r8 = 0
            android.database.Cursor r13 = r5.query(r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L39 java.lang.IllegalArgumentException -> L4f java.lang.SecurityException -> L56 java.lang.NullPointerException -> L5c
            goto L62
        L4f:
            java.lang.String r13 = oi3.C57555d0.TAG     // Catch: java.lang.Throwable -> L39
            android.util.Log.e(r13, r2)     // Catch: java.lang.Throwable -> L39
        L54:
            r13 = r3
            goto L62
        L56:
            java.lang.String r13 = oi3.C57555d0.TAG     // Catch: java.lang.Throwable -> L39
            android.util.Log.e(r13, r2)     // Catch: java.lang.Throwable -> L39
            goto L54
        L5c:
            java.lang.String r13 = oi3.C57555d0.TAG     // Catch: java.lang.Throwable -> L39
            android.util.Log.e(r13, r2)     // Catch: java.lang.Throwable -> L39
            goto L54
        L62:
            if (r13 == 0) goto L80
        L64:
            boolean r0 = r13.moveToNext()     // Catch: java.lang.Throwable -> L7a
            if (r0 == 0) goto L80
            int r0 = r13.getColumnIndex(r1)     // Catch: java.lang.Throwable -> L7a
            int r0 = r13.getInt(r0)     // Catch: java.lang.Throwable -> L7a
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> L7a
            r4.add(r0)     // Catch: java.lang.Throwable -> L7a
            goto L64
        L7a:
            r0 = move-exception
            r11 = r0
            r0 = r13
            r13 = r11
            goto L8a
        L7f:
            r13 = r3
        L80:
            if (r13 != 0) goto L83
            goto L86
        L83:
            r13.close()     // Catch: java.lang.Throwable -> L87
        L86:
            return r4
        L87:
            r0 = move-exception
            r13 = r0
            goto L91
        L8a:
            if (r0 != 0) goto L8d
            goto L90
        L8d:
            r0.close()     // Catch: java.lang.Throwable -> L87
        L90:
            throw r13     // Catch: java.lang.Throwable -> L87
        L91:
            ti3.C72602a.m228781b(r13, r12)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: oi3.C57555d0.m179838o(oi3.d0$e):java.util.TreeSet");
    }

    /* renamed from: s */
    public final f m179839s(List<? extends e> appInfoList, int[] versionSpec) {
        if (C72602a.m228783d(this)) {
            return null;
        }
        try {
            m179832z();
            if (appInfoList == null) {
                return f.INSTANCE.m179853b();
            }
            for (e eVar : appInfoList) {
                int iM179817h = m179817h(eVar.m179848b(), m179827u(), versionSpec);
                if (iM179817h != -1) {
                    return f.INSTANCE.m179852a(eVar, iM179817h);
                }
            }
            return f.INSTANCE.m179853b();
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
            return null;
        }
    }

    /* compiled from: NativeProtocol.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\u0007\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b\u0007\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u0003J\u0015\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Loi3/d0$e;", "", "<init>", "()V", "", "d", "()Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "", PhoneLaunchActivity.TAG, "Ljava/util/TreeSet;", "", "b", "()Ljava/util/TreeSet;", "", "force", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Z)V", "Ljava/util/TreeSet;", "availableVersions", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: oi3.d0$e */
    public static abstract class e {

        /* renamed from: a, reason: from kotlin metadata */
        public TreeSet<Integer> availableVersions;

        /* JADX WARN: Removed duplicated region for block: B:14:0x001e A[Catch: all -> 0x001c, TryCatch #0 {all -> 0x001c, blocks: (B:4:0x0003, B:9:0x0013, B:15:0x0026, B:17:0x002a, B:19:0x0030, B:8:0x000b, B:14:0x001e), top: B:24:0x0003 }] */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final synchronized void m179847a(boolean r2) {
            /*
                r1 = this;
                monitor-enter(r1)
                if (r2 != 0) goto L1e
                java.util.TreeSet<java.lang.Integer> r2 = r1.availableVersions     // Catch: java.lang.Throwable -> L1c
                if (r2 == 0) goto L1e
                if (r2 != 0) goto Lb
                r2 = 0
                goto L13
            Lb:
                boolean r2 = r2.isEmpty()     // Catch: java.lang.Throwable -> L1c
                java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)     // Catch: java.lang.Throwable -> L1c
            L13:
                java.lang.Boolean r0 = java.lang.Boolean.FALSE     // Catch: java.lang.Throwable -> L1c
                boolean r2 = kotlin.jvm.internal.Intrinsics.m123810e(r2, r0)     // Catch: java.lang.Throwable -> L1c
                if (r2 != 0) goto L26
                goto L1e
            L1c:
                r2 = move-exception
                goto L35
            L1e:
                oi3.d0 r2 = oi3.C57555d0.f228766a     // Catch: java.lang.Throwable -> L1c
                java.util.TreeSet r2 = oi3.C57555d0.m179815b(r2, r1)     // Catch: java.lang.Throwable -> L1c
                r1.availableVersions = r2     // Catch: java.lang.Throwable -> L1c
            L26:
                java.util.TreeSet<java.lang.Integer> r2 = r1.availableVersions     // Catch: java.lang.Throwable -> L1c
                if (r2 == 0) goto L30
                boolean r2 = r2.isEmpty()     // Catch: java.lang.Throwable -> L1c
                if (r2 == 0) goto L33
            L30:
                r1.mo179844f()     // Catch: java.lang.Throwable -> L1c
            L33:
                monitor-exit(r1)
                return
            L35:
                monitor-exit(r1)     // Catch: java.lang.Throwable -> L1c
                throw r2
            */
            throw new UnsupportedOperationException("Method not decompiled: oi3.C57555d0.e.m179847a(boolean):void");
        }

        /* JADX WARN: Removed duplicated region for block: B:9:0x0018  */
        /* renamed from: b */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.util.TreeSet<java.lang.Integer> m179848b() {
            /*
                r2 = this;
                java.util.TreeSet<java.lang.Integer> r0 = r2.availableVersions
                if (r0 == 0) goto L18
                if (r0 != 0) goto L8
                r0 = 0
                goto L10
            L8:
                boolean r0 = r0.isEmpty()
                java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            L10:
                java.lang.Boolean r1 = java.lang.Boolean.FALSE
                boolean r0 = kotlin.jvm.internal.Intrinsics.m123810e(r0, r1)
                if (r0 != 0) goto L1c
            L18:
                r0 = 0
                r2.m179847a(r0)
            L1c:
                java.util.TreeSet<java.lang.Integer> r2 = r2.availableVersions
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: oi3.C57555d0.e.m179848b():java.util.TreeSet");
        }

        /* renamed from: c */
        public abstract String mo179840c();

        @NotNull
        /* renamed from: d */
        public abstract String mo179841d();

        @NotNull
        /* renamed from: e */
        public String mo179843e() {
            return "id_token,token,signed_request,graph_domain";
        }

        /* renamed from: f */
        public void mo179844f() {
        }
    }
}
