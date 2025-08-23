package com.facebook.login;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.facebook.AccessToken;
import com.facebook.AuthenticationToken;
import com.facebook.C18749v;
import com.facebook.FacebookActivity;
import com.facebook.FacebookException;
import com.facebook.InterfaceC18617i;
import com.facebook.InterfaceC18628j;
import com.facebook.Profile;
import com.facebook.login.LoginClient;
import java.security.NoSuchAlgorithmException;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41081x;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.C41405k;
import oi3.C57552c;
import oi3.C57556e;
import oi3.C57571l0;
import org.jetbrains.annotations.NotNull;
import p224f.InterfaceC26146d;
import p499p.C59132c;

/* compiled from: LoginManager.kt */
@Metadata(m122959d1 = {"\u0000¶\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\n\b\u0016\u0018\u0000 \u001d2\u00020\u0001:\u0003LRXB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0013\u001a\u00020\u00072\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u0013\u0010\u0014JS\u0010\u001d\u001a\u00020\u00072\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0016\u001a\u00020\u00152\u0014\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010\u001f\u001a\u00020\u001b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\u001b2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b#\u0010$JO\u0010/\u001a\u00020\u00072\b\u0010&\u001a\u0004\u0018\u00010%2\b\u0010(\u001a\u0004\u0018\u00010'2\b\u0010)\u001a\u0004\u0018\u00010\f2\b\u0010\u001a\u001a\u0004\u0018\u00010*2\u0006\u0010+\u001a\u00020\u001b2\u000e\u0010.\u001a\n\u0012\u0004\u0012\u00020-\u0018\u00010,H\u0002¢\u0006\u0004\b/\u00100J\u0017\u00102\u001a\u00020\u00072\u0006\u00101\u001a\u00020\u001bH\u0002¢\u0006\u0004\b2\u00103J'\u00106\u001a\u00020\u00072\b\u00105\u001a\u0004\u0018\u0001042\u000e\u0010.\u001a\n\u0012\u0004\u0012\u00020-\u0018\u00010,¢\u0006\u0004\b6\u00107J3\u0010;\u001a\u00020\u001b2\u0006\u00109\u001a\u0002082\b\u0010:\u001a\u0004\u0018\u00010!2\u0010\b\u0002\u0010.\u001a\n\u0012\u0004\u0012\u00020-\u0018\u00010,H\u0017¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020\u0007H\u0016¢\u0006\u0004\b=\u0010\u0003J%\u0010@\u001a\u00020\u00072\u0006\u0010?\u001a\u00020>2\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b@\u0010AJ\u001d\u0010D\u001a\u00020\u00072\u0006\u0010?\u001a\u00020>2\u0006\u0010C\u001a\u00020B¢\u0006\u0004\bD\u0010EJ\u0017\u0010F\u001a\u00020\f2\u0006\u0010C\u001a\u00020BH\u0014¢\u0006\u0004\bF\u0010GJ\u0017\u0010H\u001a\u00020!2\u0006\u0010\r\u001a\u00020\fH\u0014¢\u0006\u0004\bH\u0010IR$\u0010P\u001a\u00020J2\u0006\u0010K\u001a\u00020J8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\bN\u0010OR$\u0010V\u001a\u00020Q2\u0006\u0010K\u001a\u00020Q8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bR\u0010S\u001a\u0004\bT\u0010UR\u0014\u0010Z\u001a\u00020W8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010YR$\u0010_\u001a\u00020\u00052\u0006\u0010K\u001a\u00020\u00058\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^R\u0018\u0010a\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010\\R\u0016\u0010c\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010bR$\u0010h\u001a\u00020d2\u0006\u0010K\u001a\u00020d8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b/\u0010e\u001a\u0004\bf\u0010gR$\u0010i\u001a\u00020\u001b2\u0006\u0010K\u001a\u00020\u001b8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bH\u0010b\u001a\u0004\bi\u0010jR$\u0010m\u001a\u00020\u001b2\u0006\u0010K\u001a\u00020\u001b8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bk\u0010b\u001a\u0004\bl\u0010j¨\u0006n"}, m122960d2 = {"Lcom/facebook/login/x;", "", "<init>", "()V", "", "", "permissions", "", "x", "(Ljava/util/Collection;)V", "Lcom/facebook/login/d0;", "startActivityDelegate", "Lcom/facebook/login/LoginClient$Request;", ReqResponseLog.KEY_REQUEST, "u", "(Lcom/facebook/login/d0;Lcom/facebook/login/LoginClient$Request;)V", "Landroid/content/Context;", "context", "loginRequest", "n", "(Landroid/content/Context;Lcom/facebook/login/LoginClient$Request;)V", "Lcom/facebook/login/LoginClient$Result$a;", "result", "", "resultExtras", "Ljava/lang/Exception;", "exception", "", "wasLoginActivityTried", "j", "(Landroid/content/Context;Lcom/facebook/login/LoginClient$Result$a;Ljava/util/Map;Ljava/lang/Exception;ZLcom/facebook/login/LoginClient$Request;)V", "w", "(Lcom/facebook/login/d0;Lcom/facebook/login/LoginClient$Request;)Z", "Landroid/content/Intent;", CancelUrlParams.intent, "s", "(Landroid/content/Intent;)Z", "Lcom/facebook/AccessToken;", "newToken", "Lcom/facebook/AuthenticationToken;", "newIdToken", "origRequest", "Lcom/facebook/FacebookException;", "isCanceled", "Lcom/facebook/j;", "Lcom/facebook/login/y;", "callback", "g", "(Lcom/facebook/AccessToken;Lcom/facebook/AuthenticationToken;Lcom/facebook/login/LoginClient$Request;Lcom/facebook/FacebookException;ZLcom/facebook/j;)V", "isExpressLoginAllowed", "t", "(Z)V", "Lcom/facebook/i;", "callbackManager", "q", "(Lcom/facebook/i;Lcom/facebook/j;)V", "", "resultCode", "data", "o", "(ILandroid/content/Intent;Lcom/facebook/j;)Z", "m", "Landroid/app/Activity;", "activity", "l", "(Landroid/app/Activity;Ljava/util/Collection;)V", "Lcom/facebook/login/o;", "loginConfig", "k", "(Landroid/app/Activity;Lcom/facebook/login/o;)V", PhoneLaunchActivity.TAG, "(Lcom/facebook/login/o;)Lcom/facebook/login/LoginClient$Request;", "h", "(Lcom/facebook/login/LoginClient$Request;)Landroid/content/Intent;", "Lcom/facebook/login/n;", "<set-?>", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lcom/facebook/login/n;", "getLoginBehavior", "()Lcom/facebook/login/n;", "loginBehavior", "Lcom/facebook/login/d;", "b", "Lcom/facebook/login/d;", "getDefaultAudience", "()Lcom/facebook/login/d;", "defaultAudience", "Landroid/content/SharedPreferences;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Landroid/content/SharedPreferences;", "sharedPreferences", "d", "Ljava/lang/String;", "getAuthType", "()Ljava/lang/String;", "authType", "e", "messengerPageId", "Z", "resetMessengerState", "Lcom/facebook/login/z;", "Lcom/facebook/login/z;", "getLoginTargetApp", "()Lcom/facebook/login/z;", "loginTargetApp", "isFamilyLogin", "()Z", "i", "getShouldSkipAccountDeduplication", "shouldSkipAccountDeduplication", "facebook-common_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: com.facebook.login.x */
/* loaded from: classes9.dex */
public class C18692x {

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: k */
    @NotNull
    public static final Set<String> f60854k;

    /* renamed from: l */
    @NotNull
    public static final String f60855l;

    /* renamed from: m */
    public static volatile C18692x f60856m;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final SharedPreferences sharedPreferences;

    /* renamed from: e, reason: from kotlin metadata */
    public String messengerPageId;

    /* renamed from: f, reason: from kotlin metadata */
    public boolean resetMessengerState;

    /* renamed from: h, reason: from kotlin metadata */
    public boolean isFamilyLogin;

    /* renamed from: i, reason: from kotlin metadata */
    public boolean shouldSkipAccountDeduplication;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public EnumC18683n loginBehavior = EnumC18683n.NATIVE_WITH_FALLBACK;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public EnumC18672d defaultAudience = EnumC18672d.FRIENDS;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public String authType = "rerequest";

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public EnumC18694z loginTargetApp = EnumC18694z.FACEBOOK;

    /* compiled from: LoginManager.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0010\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Lcom/facebook/login/x$a;", "Lcom/facebook/login/d0;", "Landroid/app/Activity;", "activity", "<init>", "(Landroid/app/Activity;)V", "Landroid/content/Intent;", CancelUrlParams.intent, "", "requestCode", "", "startActivityForResult", "(Landroid/content/Intent;I)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroid/app/Activity;", "()Landroid/app/Activity;", "activityContext", "facebook-common_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: com.facebook.login.x$a */
    public static final class a implements InterfaceC18673d0 {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final Activity activityContext;

        public a(@NotNull Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            this.activityContext = activity;
        }

        @Override // com.facebook.login.InterfaceC18673d0
        @NotNull
        /* renamed from: a, reason: from getter */
        public Activity getActivityContext() {
            return this.activityContext;
        }

        @Override // com.facebook.login.InterfaceC18673d0
        public void startActivityForResult(@NotNull Intent intent, int requestCode) {
            Intrinsics.checkNotNullParameter(intent, "intent");
            getActivityContext().startActivityForResult(intent, requestCode);
        }
    }

    /* compiled from: LoginManager.kt */
    @Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u000e\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000bJ)\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0007¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00070\u00158BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001b\u0010\u001aR\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00070\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001e\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001e\u0010\u001aR\u0014\u0010\u001f\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001f\u0010\u001aR\u0014\u0010 \u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u001aR\u0016\u0010!\u001a\u00020\u00048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006#"}, m122960d2 = {"Lcom/facebook/login/x$b;", "", "<init>", "()V", "Lcom/facebook/login/x;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lcom/facebook/login/x;", "", "permission", "", "e", "(Ljava/lang/String;)Z", "Lcom/facebook/login/LoginClient$Request;", ReqResponseLog.KEY_REQUEST, "Lcom/facebook/AccessToken;", "newToken", "Lcom/facebook/AuthenticationToken;", "newIdToken", "Lcom/facebook/login/y;", "b", "(Lcom/facebook/login/LoginClient$Request;Lcom/facebook/AccessToken;Lcom/facebook/AuthenticationToken;)Lcom/facebook/login/y;", "", "d", "()Ljava/util/Set;", "otherPublishPermissions", "EXPRESS_LOGIN_ALLOWED", "Ljava/lang/String;", "MANAGE_PERMISSION_PREFIX", "OTHER_PUBLISH_PERMISSIONS", "Ljava/util/Set;", "PREFERENCE_LOGIN_MANAGER", "PUBLISH_PERMISSION_PREFIX", "TAG", "instance", "Lcom/facebook/login/x;", "facebook-common_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: com.facebook.login.x$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        /* renamed from: b */
        public final LoginResult m49290b(@NotNull LoginClient.Request request, @NotNull AccessToken newToken, AuthenticationToken newIdToken) {
            Intrinsics.checkNotNullParameter(request, "request");
            Intrinsics.checkNotNullParameter(newToken, "newToken");
            Set<String> setM49133p = request.m49133p();
            Set setU1 = CollectionsKt.m123360u1(CollectionsKt.m123355s0(newToken.m48637k()));
            if (request.getIsRerequest()) {
                setU1.retainAll(setM49133p);
            }
            Set setU12 = CollectionsKt.m123360u1(CollectionsKt.m123355s0(setM49133p));
            setU12.removeAll(setU1);
            return new LoginResult(newToken, newIdToken, setU1, setU12);
        }

        @JvmStatic
        @NotNull
        /* renamed from: c */
        public C18692x m49291c() {
            if (C18692x.f60856m == null) {
                synchronized (this) {
                    C18692x.f60856m = new C18692x();
                    Unit unit = Unit.f159932a;
                }
            }
            C18692x c18692x = C18692x.f60856m;
            if (c18692x != null) {
                return c18692x;
            }
            Intrinsics.m123828w("instance");
            throw null;
        }

        /* renamed from: d */
        public final Set<String> m49292d() {
            return C41081x.m123634j("ads_management", "create_event", "rsvp_event");
        }

        @JvmStatic
        /* renamed from: e */
        public final boolean m49293e(String permission) {
            if (permission != null) {
                return C41405k.m130413P(permission, "publish", false, 2, null) || C41405k.m130413P(permission, "manage", false, 2, null) || C18692x.f60854k.contains(permission);
            }
            return false;
        }

        public Companion() {
        }
    }

    /* compiled from: LoginManager.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\f"}, m122960d2 = {"Lcom/facebook/login/x$c;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/facebook/login/u;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/content/Context;)Lcom/facebook/login/u;", "b", "Lcom/facebook/login/u;", "logger", "facebook-common_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: com.facebook.login.x$c */
    public static final class c {

        /* renamed from: a */
        @NotNull
        public static final c f60867a = new c();

        /* renamed from: b, reason: from kotlin metadata */
        public static C18689u logger;

        /* JADX WARN: Removed duplicated region for block: B:12:0x000f A[Catch: all -> 0x0008, TRY_ENTER, TryCatch #0 {, blocks: (B:4:0x0003, B:12:0x000f, B:14:0x0013, B:15:0x001e), top: B:20:0x0003 }] */
        /* JADX WARN: Removed duplicated region for block: B:9:0x000c A[DONT_GENERATE] */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final synchronized com.facebook.login.C18689u m49294a(android.content.Context r3) {
            /*
                r2 = this;
                monitor-enter(r2)
                if (r3 != 0) goto La
                android.content.Context r3 = com.facebook.C18749v.m49442l()     // Catch: java.lang.Throwable -> L8
                goto La
            L8:
                r3 = move-exception
                goto L22
            La:
                if (r3 != 0) goto Lf
                monitor-exit(r2)
                r2 = 0
                return r2
            Lf:
                com.facebook.login.u r0 = com.facebook.login.C18692x.c.logger     // Catch: java.lang.Throwable -> L8
                if (r0 != 0) goto L1e
                com.facebook.login.u r0 = new com.facebook.login.u     // Catch: java.lang.Throwable -> L8
                java.lang.String r1 = com.facebook.C18749v.m49443m()     // Catch: java.lang.Throwable -> L8
                r0.<init>(r3, r1)     // Catch: java.lang.Throwable -> L8
                com.facebook.login.C18692x.c.logger = r0     // Catch: java.lang.Throwable -> L8
            L1e:
                com.facebook.login.u r3 = com.facebook.login.C18692x.c.logger     // Catch: java.lang.Throwable -> L8
                monitor-exit(r2)
                return r3
            L22:
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L8
                throw r3
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facebook.login.C18692x.c.m49294a(android.content.Context):com.facebook.login.u");
        }
    }

    static {
        Companion companion = new Companion(null);
        INSTANCE = companion;
        f60854k = companion.m49292d();
        String string = C18692x.class.toString();
        Intrinsics.checkNotNullExpressionValue(string, "LoginManager::class.java.toString()");
        f60855l = string;
    }

    public C18692x() {
        C57571l0.m180003l();
        SharedPreferences sharedPreferences = C18749v.m49442l().getSharedPreferences("com.facebook.loginManager", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getApplicationContext().getSharedPreferences(PREFERENCE_LOGIN_MANAGER, Context.MODE_PRIVATE)");
        this.sharedPreferences = sharedPreferences;
        if (!C18749v.hasCustomTabsPrefetching || C57556e.m179854a() == null) {
            return;
        }
        C59132c.m185034a(C18749v.m49442l(), "com.android.chrome", new C18670c());
        C59132c.m185035b(C18749v.m49442l(), C18749v.m49442l().getPackageName());
    }

    @JvmStatic
    @NotNull
    /* renamed from: i */
    public static C18692x m49270i() {
        return INSTANCE.m49291c();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: p */
    public static /* synthetic */ boolean m49271p(C18692x c18692x, int i14, Intent intent, InterfaceC18628j interfaceC18628j, int i15, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onActivityResult");
        }
        if ((i15 & 4) != 0) {
            interfaceC18628j = null;
        }
        return c18692x.m49282o(i14, intent, interfaceC18628j);
    }

    /* renamed from: r */
    public static final boolean m49272r(C18692x this$0, InterfaceC18628j interfaceC18628j, int i14, Intent intent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        return this$0.m49282o(i14, intent, interfaceC18628j);
    }

    /* renamed from: v */
    public static final boolean m49273v(C18692x this$0, int i14, Intent intent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        return m49271p(this$0, i14, intent, null, 4, null);
    }

    @NotNull
    /* renamed from: f */
    public LoginClient.Request m49274f(@NotNull C18684o loginConfig) throws NoSuchAlgorithmException {
        String codeVerifier;
        Intrinsics.checkNotNullParameter(loginConfig, "loginConfig");
        EnumC18666a enumC18666a = EnumC18666a.S256;
        try {
            C18671c0 c18671c0 = C18671c0.f60789a;
            codeVerifier = C18671c0.m49215b(loginConfig.getCodeVerifier(), enumC18666a);
        } catch (FacebookException unused) {
            enumC18666a = EnumC18666a.PLAIN;
            codeVerifier = loginConfig.getCodeVerifier();
        }
        EnumC18666a enumC18666a2 = enumC18666a;
        String str = codeVerifier;
        EnumC18683n enumC18683n = this.loginBehavior;
        Set setV1 = CollectionsKt.m123362v1(loginConfig.m49232c());
        EnumC18672d enumC18672d = this.defaultAudience;
        String str2 = this.authType;
        String strM49443m = C18749v.m49443m();
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
        LoginClient.Request request = new LoginClient.Request(enumC18683n, setV1, enumC18672d, str2, strM49443m, string, this.loginTargetApp, loginConfig.getNonce(), loginConfig.getCodeVerifier(), str, enumC18666a2);
        request.m49116B(AccessToken.INSTANCE.m48652g());
        request.m49140x(this.messengerPageId);
        request.m49117C(this.resetMessengerState);
        request.m49139w(this.isFamilyLogin);
        request.m49118D(this.shouldSkipAccountDeduplication);
        return request;
    }

    /* renamed from: g */
    public final void m49275g(AccessToken newToken, AuthenticationToken newIdToken, LoginClient.Request origRequest, FacebookException exception, boolean isCanceled, InterfaceC18628j<LoginResult> callback) {
        if (newToken != null) {
            AccessToken.INSTANCE.m48654i(newToken);
            Profile.INSTANCE.m48805a();
        }
        if (newIdToken != null) {
            AuthenticationToken.INSTANCE.m48663a(newIdToken);
        }
        if (callback != null) {
            LoginResult loginResultM49290b = (newToken == null || origRequest == null) ? null : INSTANCE.m49290b(origRequest, newToken, newIdToken);
            if (isCanceled || (loginResultM49290b != null && loginResultM49290b.m49296b().isEmpty())) {
                callback.onCancel();
                return;
            }
            if (exception != null) {
                callback.onError(exception);
            } else {
                if (newToken == null || loginResultM49290b == null) {
                    return;
                }
                m49285t(true);
                callback.onSuccess(loginResultM49290b);
            }
        }
    }

    @NotNull
    /* renamed from: h */
    public Intent m49276h(@NotNull LoginClient.Request request) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intent intent = new Intent();
        intent.setClass(C18749v.m49442l(), FacebookActivity.class);
        intent.setAction(request.getLoginBehavior().toString());
        Bundle bundle = new Bundle();
        bundle.putParcelable(ReqResponseLog.KEY_REQUEST, request);
        intent.putExtra("com.facebook.LoginFragment:Request", bundle);
        return intent;
    }

    /* renamed from: j */
    public final void m49277j(Context context, LoginClient.Result.EnumC18652a result, Map<String, String> resultExtras, Exception exception, boolean wasLoginActivityTried, LoginClient.Request request) {
        C18689u c18689uM49294a = c.f60867a.m49294a(context);
        if (c18689uM49294a == null) {
            return;
        }
        if (request == null) {
            C18689u.m49253k(c18689uM49294a, "fb_mobile_login_complete", "Unexpected call to logCompleteLogin with null pendingAuthorizationRequest.", null, 4, null);
            return;
        }
        HashMap map = new HashMap();
        map.put("try_login_activity", wasLoginActivityTried ? "1" : "0");
        c18689uM49294a.m49258f(request.getAuthId(), map, result, resultExtras, exception, request.getIsFamilyLogin() ? "foa_mobile_login_complete" : "fb_mobile_login_complete");
    }

    /* renamed from: k */
    public final void m49278k(@NotNull Activity activity, @NotNull C18684o loginConfig) throws FacebookException, NoSuchAlgorithmException {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(loginConfig, "loginConfig");
        if (activity instanceof InterfaceC26146d) {
            Log.w(f60855l, "You're calling logging in Facebook with an activity supports androidx activity result APIs. Please follow our document to upgrade to new APIs to avoid overriding onActivityResult().");
        }
        m49286u(new a(activity), m49274f(loginConfig));
    }

    /* renamed from: l */
    public final void m49279l(@NotNull Activity activity, Collection<String> permissions) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        m49288x(permissions);
        m49278k(activity, new C18684o(permissions, null, 2, null));
    }

    /* renamed from: m */
    public void m49280m() {
        AccessToken.INSTANCE.m48654i(null);
        AuthenticationToken.INSTANCE.m48663a(null);
        Profile.INSTANCE.m48807c(null);
        m49285t(false);
    }

    /* renamed from: n */
    public final void m49281n(Context context, LoginClient.Request loginRequest) {
        C18689u c18689uM49294a = c.f60867a.m49294a(context);
        if (c18689uM49294a == null || loginRequest == null) {
            return;
        }
        c18689uM49294a.m49260i(loginRequest, loginRequest.getIsFamilyLogin() ? "foa_mobile_login_start" : "fb_mobile_login_start");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0052  */
    @kotlin.jvm.JvmOverloads
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean m49282o(int r16, android.content.Intent r17, com.facebook.InterfaceC18628j<com.facebook.login.LoginResult> r18) {
        /*
            r15 = this;
            r0 = r16
            r1 = r17
            com.facebook.login.LoginClient$Result$a r2 = com.facebook.login.LoginClient.Result.EnumC18652a.ERROR
            r3 = 1
            r4 = 0
            r5 = 0
            if (r1 == 0) goto L47
            java.lang.Class<com.facebook.login.LoginClient$Result> r6 = com.facebook.login.LoginClient.Result.class
            java.lang.ClassLoader r6 = r6.getClassLoader()
            r1.setExtrasClassLoader(r6)
            java.lang.String r6 = "com.facebook.LoginFragment:Result"
            android.os.Parcelable r1 = r1.getParcelableExtra(r6)
            com.facebook.login.LoginClient$Result r1 = (com.facebook.login.LoginClient.Result) r1
            if (r1 == 0) goto L52
            com.facebook.login.LoginClient$Request r2 = r1.com.expedia.cars.utils.ReqResponseLog.KEY_REQUEST java.lang.String
            com.facebook.login.LoginClient$Result$a r6 = r1.com.expedia.bookings.universallogin.UniversalLoginWebViewClientViewModel.PARAM_KEY_CODE java.lang.String
            r7 = -1
            if (r0 == r7) goto L2c
            if (r0 == 0) goto L2a
        L27:
            r0 = r4
            r7 = r0
            goto L3f
        L2a:
            r5 = r3
            goto L27
        L2c:
            com.facebook.login.LoginClient$Result$a r0 = com.facebook.login.LoginClient.Result.EnumC18652a.SUCCESS
            if (r6 != r0) goto L35
            com.facebook.AccessToken r0 = r1.token
            com.facebook.AuthenticationToken r7 = r1.authenticationToken
            goto L3f
        L35:
            com.facebook.FacebookAuthorizationException r0 = new com.facebook.FacebookAuthorizationException
            java.lang.String r7 = r1.errorMessage
            r0.<init>(r7)
            r7 = r4
            r4 = r0
            r0 = r7
        L3f:
            java.util.Map<java.lang.String, java.lang.String> r1 = r1.loggingExtras
            r8 = r1
            r11 = r2
            r13 = r5
            r1 = r7
            r7 = r6
            goto L58
        L47:
            if (r0 != 0) goto L52
            com.facebook.login.LoginClient$Result$a r2 = com.facebook.login.LoginClient.Result.EnumC18652a.CANCEL
            r7 = r2
            r13 = r3
            r0 = r4
            r1 = r0
            r8 = r1
            r11 = r8
            goto L58
        L52:
            r7 = r2
            r0 = r4
            r1 = r0
            r8 = r1
            r11 = r8
            r13 = r5
        L58:
            if (r4 != 0) goto L65
            if (r0 != 0) goto L65
            if (r13 != 0) goto L65
            com.facebook.FacebookException r4 = new com.facebook.FacebookException
            java.lang.String r2 = "Unexpected call to LoginManager.onActivityResult"
            r4.<init>(r2)
        L65:
            r12 = r4
            r10 = 1
            r6 = 0
            r5 = r15
            r9 = r12
            r5.m49277j(r6, r7, r8, r9, r10, r11)
            r14 = r18
            r10 = r1
            r8 = r5
            r9 = r0
            r8.m49275g(r9, r10, r11, r12, r13, r14)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.login.C18692x.m49282o(int, android.content.Intent, com.facebook.j):boolean");
    }

    /* renamed from: q */
    public final void m49283q(InterfaceC18617i callbackManager, final InterfaceC18628j<LoginResult> callback) {
        if (!(callbackManager instanceof C57552c)) {
            throw new FacebookException("Unexpected CallbackManager, please use the provided Factory.");
        }
        ((C57552c) callbackManager).m179801c(C57552c.c.Login.m179807b(), new C57552c.a() { // from class: com.facebook.login.v
            @Override // oi3.C57552c.a
            /* renamed from: a */
            public final boolean mo49264a(int i14, Intent intent) {
                return C18692x.m49272r(this.f60850a, callback, i14, intent);
            }
        });
    }

    /* renamed from: s */
    public final boolean m49284s(Intent intent) {
        return C18749v.m49442l().getPackageManager().resolveActivity(intent, 0) != null;
    }

    /* renamed from: t */
    public final void m49285t(boolean isExpressLoginAllowed) {
        SharedPreferences.Editor editorEdit = this.sharedPreferences.edit();
        editorEdit.putBoolean("express_login_allowed", isExpressLoginAllowed);
        editorEdit.apply();
    }

    /* renamed from: u */
    public final void m49286u(InterfaceC18673d0 startActivityDelegate, LoginClient.Request request) throws FacebookException {
        m49281n(startActivityDelegate.getActivityContext(), request);
        C57552c.INSTANCE.m179804c(C57552c.c.Login.m179807b(), new C57552c.a() { // from class: com.facebook.login.w
            @Override // oi3.C57552c.a
            /* renamed from: a */
            public final boolean mo49264a(int i14, Intent intent) {
                return C18692x.m49273v(this.f60852a, i14, intent);
            }
        });
        if (m49287w(startActivityDelegate, request)) {
            return;
        }
        FacebookException facebookException = new FacebookException("Log in attempt failed: FacebookActivity could not be started. Please make sure you added FacebookActivity to the AndroidManifest.");
        m49277j(startActivityDelegate.getActivityContext(), LoginClient.Result.EnumC18652a.ERROR, null, facebookException, false, request);
        throw facebookException;
    }

    /* renamed from: w */
    public final boolean m49287w(InterfaceC18673d0 startActivityDelegate, LoginClient.Request request) {
        Intent intentM49276h = m49276h(request);
        if (!m49284s(intentM49276h)) {
            return false;
        }
        try {
            startActivityDelegate.startActivityForResult(intentM49276h, LoginClient.INSTANCE.m49158b());
            return true;
        } catch (ActivityNotFoundException unused) {
            return false;
        }
    }

    /* renamed from: x */
    public final void m49288x(Collection<String> permissions) {
        if (permissions == null) {
            return;
        }
        for (String str : permissions) {
            if (INSTANCE.m49293e(str)) {
                throw new FacebookException("Cannot pass a publish or manage permission (" + str + ") to a request for read authorization");
            }
        }
    }
}
