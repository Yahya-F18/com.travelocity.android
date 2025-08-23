package com.facebook.login;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Html;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC4017l;
import androidx.fragment.app.FragmentActivity;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.universallogin.UniversalLoginWebViewClientViewModel;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.facebook.AccessToken;
import com.facebook.AsyncTaskC18753z;
import com.facebook.C18593b0;
import com.facebook.C18749v;
import com.facebook.EnumC18597c0;
import com.facebook.EnumC18606g;
import com.facebook.FacebookActivity;
import com.facebook.FacebookException;
import com.facebook.FacebookRequestError;
import com.facebook.GraphRequest;
import com.facebook.common.C18598R;
import com.facebook.login.LoginClient;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.EnumSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.collections.C41077t;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import mi3.C52305a;
import oi3.C57569k0;
import oi3.C57571l0;
import oi3.C57578p;
import oi3.C57583t;
import oi3.EnumC57563h0;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import yh3.C85456c0;

/* compiled from: DeviceAuthDialog.kt */
@Metadata(m122959d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u0000 \u001f2\u00020\u0001:\u0003mnoB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000e\u001a\u00020\r2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0018\u0010\u0003J\u0017\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001d\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u001eH\u0016¢\u0006\u0004\b!\u0010\"J\u0017\u0010%\u001a\u00020\n2\u0006\u0010$\u001a\u00020#H\u0014¢\u0006\u0004\b%\u0010&J\u0017\u0010(\u001a\u00020'2\u0006\u0010$\u001a\u00020#H\u0015¢\u0006\u0004\b(\u0010)J\u0017\u0010,\u001a\u00020\u00122\u0006\u0010+\u001a\u00020*H\u0014¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u0012H\u0014¢\u0006\u0004\b.\u0010\u0003J\u000f\u0010/\u001a\u00020#H\u0014¢\u0006\u0004\b/\u00100J\u0017\u00103\u001a\u00020\u00122\u0006\u00102\u001a\u000201H\u0002¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\u0012H\u0002¢\u0006\u0004\b5\u0010\u0003J\u000f\u00106\u001a\u00020\u0012H\u0002¢\u0006\u0004\b6\u0010\u0003JC\u0010?\u001a\u00020\u00122\u0006\u00107\u001a\u00020\u001e2\u0006\u00109\u001a\u0002082\u0006\u0010:\u001a\u00020\u001e2\u0006\u0010;\u001a\u00020\u001e2\b\u0010=\u001a\u0004\u0018\u00010<2\b\u0010>\u001a\u0004\u0018\u00010<H\u0002¢\u0006\u0004\b?\u0010@J)\u0010C\u001a\u00020\u00122\u0006\u0010:\u001a\u00020\u001e2\u0006\u0010B\u001a\u00020A2\b\u0010>\u001a\u0004\u0018\u00010AH\u0002¢\u0006\u0004\bC\u0010DJ;\u0010E\u001a\u00020\u00122\u0006\u00107\u001a\u00020\u001e2\u0006\u00109\u001a\u0002082\u0006\u0010:\u001a\u00020\u001e2\b\u0010=\u001a\u0004\u0018\u00010<2\b\u0010>\u001a\u0004\u0018\u00010<H\u0002¢\u0006\u0004\bE\u0010FR\u0016\u0010I\u001a\u00020\n8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bG\u0010HR\u0016\u0010M\u001a\u00020J8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bK\u0010LR\u0016\u0010O\u001a\u00020J8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bN\u0010LR\u0018\u0010S\u001a\u0004\u0018\u00010P8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR\u0014\u0010W\u001a\u00020T8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010VR\u0018\u0010[\u001a\u0004\u0018\u00010X8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010ZR\u001c\u0010_\u001a\b\u0012\u0002\b\u0003\u0018\u00010\\8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010^R\u0018\u00102\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010aR\u0016\u0010d\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010cR\u0016\u0010f\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010cR\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010hR\u0014\u0010l\u001a\u00020i8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bj\u0010k¨\u0006p"}, m122960d2 = {"Lcom/facebook/login/DeviceAuthDialog;", "Landroidx/fragment/app/l;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Landroid/content/DialogInterface;", "dialog", "", "onDismiss", "(Landroid/content/DialogInterface;)V", "outState", "onSaveInstanceState", "(Landroid/os/Bundle;)V", "onDestroyView", "Lcom/facebook/login/LoginClient$Request;", ReqResponseLog.KEY_REQUEST, "r0", "(Lcom/facebook/login/LoginClient$Request;)V", "", "", "o", "()Ljava/util/Map;", "q", "()Ljava/lang/String;", "", "isSmartLogin", "t", "(Z)Landroid/view/View;", "", "r", "(Z)I", "Lcom/facebook/FacebookException;", "ex", "y", "(Lcom/facebook/FacebookException;)V", "w", Defaults.ABLY_VERSION_PARAM, "()Z", "Lcom/facebook/login/DeviceAuthDialog$RequestState;", "currentRequestState", "q0", "(Lcom/facebook/login/DeviceAuthDialog$RequestState;)V", "N", "o0", "userId", "Lcom/facebook/login/DeviceAuthDialog$b;", "permissions", "accessToken", "name", "Ljava/util/Date;", "expirationTime", "dataAccessExpirationTime", "U", "(Ljava/lang/String;Lcom/facebook/login/DeviceAuthDialog$b;Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;Ljava/util/Date;)V", "", "expiresIn", "B", "(Ljava/lang/String;JLjava/lang/Long;)V", "p", "(Ljava/lang/String;Lcom/facebook/login/DeviceAuthDialog$b;Ljava/lang/String;Ljava/util/Date;Ljava/util/Date;)V", "d", "Landroid/view/View;", "progressBar", "Landroid/widget/TextView;", "e", "Landroid/widget/TextView;", "confirmationCode", PhoneLaunchActivity.TAG, "instructions", "Lcom/facebook/login/DeviceAuthMethodHandler;", "g", "Lcom/facebook/login/DeviceAuthMethodHandler;", "deviceAuthMethodHandler", "Ljava/util/concurrent/atomic/AtomicBoolean;", "h", "Ljava/util/concurrent/atomic/AtomicBoolean;", "completed", "Lcom/facebook/z;", "i", "Lcom/facebook/z;", "currentGraphRequestPoll", "Ljava/util/concurrent/ScheduledFuture;", "j", "Ljava/util/concurrent/ScheduledFuture;", "scheduledPoll", "k", "Lcom/facebook/login/DeviceAuthDialog$RequestState;", "l", "Z", "isBeingDestroyed", "m", "isRetry", "n", "Lcom/facebook/login/LoginClient$Request;", "Lcom/facebook/GraphRequest;", "s", "()Lcom/facebook/GraphRequest;", "pollRequest", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "RequestState", "facebook-common_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* loaded from: classes9.dex */
public class DeviceAuthDialog extends DialogInterfaceOnCancelListenerC4017l {

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: p */
    @NotNull
    public static final String f60668p = "device/login";

    /* renamed from: q */
    @NotNull
    public static final String f60669q = "device/login_status";

    /* renamed from: r */
    public static final int f60670r = 1349174;

    /* renamed from: d, reason: from kotlin metadata */
    public View progressBar;

    /* renamed from: e, reason: from kotlin metadata */
    public TextView confirmationCode;

    /* renamed from: f, reason: from kotlin metadata */
    public TextView instructions;

    /* renamed from: g, reason: from kotlin metadata */
    public DeviceAuthMethodHandler deviceAuthMethodHandler;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final AtomicBoolean completed = new AtomicBoolean();

    /* renamed from: i, reason: from kotlin metadata */
    public volatile AsyncTaskC18753z currentGraphRequestPoll;

    /* renamed from: j, reason: from kotlin metadata */
    public volatile ScheduledFuture<?> scheduledPoll;

    /* renamed from: k, reason: from kotlin metadata */
    public volatile RequestState currentRequestState;

    /* renamed from: l, reason: from kotlin metadata */
    public boolean isBeingDestroyed;

    /* renamed from: m, reason: from kotlin metadata */
    public boolean isRetry;

    /* renamed from: n, reason: from kotlin metadata */
    public LoginClient.Request request;

    /* compiled from: DeviceAuthDialog.kt */
    @Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0013\b\u0002\u0018\u0000 \u00132\u00020\u0001:\u0001%B\t\b\u0010¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0014\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0006J\u000f\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR(\u0010\u001f\u001a\u0004\u0018\u00010\u00072\b\u0010\u001c\u001a\u0004\u0018\u00010\u00078\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\b\u0010\u001d\u001a\u0004\b\u001e\u0010\tR\u0018\u0010\n\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010\u001dR$\u0010#\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u001d\u001a\u0004\b!\u0010\t\"\u0004\b\"\u0010\rR\"\u0010'\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010$\u001a\u0004\b%\u0010&\"\u0004\b \u0010\u0011R\u0016\u0010\u000f\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010$¨\u0006("}, m122960d2 = {"Lcom/facebook/login/DeviceAuthDialog$RequestState;", "Landroid/os/Parcelable;", "<init>", "()V", "Landroid/os/Parcel;", "parcel", "(Landroid/os/Parcel;)V", "", "d", "()Ljava/lang/String;", "userCode", "", "h", "(Ljava/lang/String;)V", "", "lastPoll", PhoneLaunchActivity.TAG, "(J)V", "", "i", "()Z", "", "describeContents", "()I", "dest", "flags", "writeToParcel", "(Landroid/os/Parcel;I)V", "<set-?>", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "authorizationUri", "e", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "g", "requestCode", "J", "b", "()J", "interval", "facebook-common_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    public static final class RequestState implements Parcelable {

        /* renamed from: d, reason: from kotlin metadata */
        public String authorizationUri;

        /* renamed from: e, reason: from kotlin metadata */
        public String userCode;

        /* renamed from: f, reason: from kotlin metadata */
        public String requestCode;

        /* renamed from: g, reason: from kotlin metadata */
        public long interval;

        /* renamed from: h, reason: from kotlin metadata */
        public long lastPoll;

        @JvmField
        @NotNull
        public static final Parcelable.Creator<RequestState> CREATOR = new C18636a();

        /* compiled from: DeviceAuthDialog.kt */
        @Metadata(m122959d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"com/facebook/login/DeviceAuthDialog$RequestState$a", "Landroid/os/Parcelable$Creator;", "Lcom/facebook/login/DeviceAuthDialog$RequestState;", "Landroid/os/Parcel;", "parcel", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/os/Parcel;)Lcom/facebook/login/DeviceAuthDialog$RequestState;", "", "size", "", "b", "(I)[Lcom/facebook/login/DeviceAuthDialog$RequestState;", "facebook-common_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
        /* renamed from: com.facebook.login.DeviceAuthDialog$RequestState$a */
        public static final class C18636a implements Parcelable.Creator<RequestState> {
            @Override // android.os.Parcelable.Creator
            @NotNull
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public RequestState createFromParcel(@NotNull Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new RequestState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            @NotNull
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public RequestState[] newArray(int size) {
                return new RequestState[size];
            }
        }

        public RequestState() {
        }

        /* renamed from: a, reason: from getter */
        public final String getAuthorizationUri() {
            return this.authorizationUri;
        }

        /* renamed from: b, reason: from getter */
        public final long getInterval() {
            return this.interval;
        }

        /* renamed from: c, reason: from getter */
        public final String getRequestCode() {
            return this.requestCode;
        }

        /* renamed from: d, reason: from getter */
        public final String getUserCode() {
            return this.userCode;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        /* renamed from: e */
        public final void m49052e(long j14) {
            this.interval = j14;
        }

        /* renamed from: f */
        public final void m49053f(long lastPoll) {
            this.lastPoll = lastPoll;
        }

        /* renamed from: g */
        public final void m49054g(String str) {
            this.requestCode = str;
        }

        /* renamed from: h */
        public final void m49055h(String userCode) {
            this.userCode = userCode;
            StringCompanionObject stringCompanionObject = StringCompanionObject.f160334a;
            String str = String.format(Locale.ENGLISH, "https://facebook.com/device?user_code=%1$s&qr=1", Arrays.copyOf(new Object[]{userCode}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "java.lang.String.format(locale, format, *args)");
            this.authorizationUri = str;
        }

        /* renamed from: i */
        public final boolean m49056i() {
            return this.lastPoll != 0 && (new Date().getTime() - this.lastPoll) - (this.interval * 1000) < 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.authorizationUri);
            dest.writeString(this.userCode);
            dest.writeString(this.requestCode);
            dest.writeLong(this.interval);
            dest.writeLong(this.lastPoll);
        }

        public RequestState(@NotNull Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            this.authorizationUri = parcel.readString();
            this.userCode = parcel.readString();
            this.requestCode = parcel.readString();
            this.interval = parcel.readLong();
            this.lastPoll = parcel.readLong();
        }
    }

    /* compiled from: DeviceAuthDialog.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\u000bR\u0014\u0010\r\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lcom/facebook/login/DeviceAuthDialog$a;", "", "<init>", "()V", "Lorg/json/JSONObject;", "result", "Lcom/facebook/login/DeviceAuthDialog$b;", "b", "(Lorg/json/JSONObject;)Lcom/facebook/login/DeviceAuthDialog$b;", "", "LOGIN_ERROR_SUBCODE_AUTHORIZATION_DECLINED", "I", "LOGIN_ERROR_SUBCODE_CODE_EXPIRED", "LOGIN_ERROR_SUBCODE_EXCESSIVE_POLLING", "", "REQUEST_STATE_KEY", "Ljava/lang/String;", "facebook-common_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: com.facebook.login.DeviceAuthDialog$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: b */
        public final C18639b m49060b(JSONObject result) throws JSONException {
            String strOptString;
            JSONArray jSONArray = result.getJSONObject("permissions").getJSONArray("data");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            int length = jSONArray.length();
            if (length > 0) {
                int i14 = 0;
                while (true) {
                    int i15 = i14 + 1;
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i14);
                    String permission = jSONObjectOptJSONObject.optString("permission");
                    Intrinsics.checkNotNullExpressionValue(permission, "permission");
                    if (permission.length() != 0 && !Intrinsics.m123810e(permission, "installed") && (strOptString = jSONObjectOptJSONObject.optString("status")) != null) {
                        int iHashCode = strOptString.hashCode();
                        if (iHashCode != -1309235419) {
                            if (iHashCode != 280295099) {
                                if (iHashCode == 568196142 && strOptString.equals("declined")) {
                                    arrayList2.add(permission);
                                }
                            } else if (strOptString.equals("granted")) {
                                arrayList.add(permission);
                            }
                        } else if (strOptString.equals("expired")) {
                            arrayList3.add(permission);
                        }
                    }
                    if (i15 >= length) {
                        break;
                    }
                    i14 = i15;
                }
            }
            return new C18639b(arrayList, arrayList2, arrayList3);
        }

        public Companion() {
        }
    }

    /* compiled from: DeviceAuthDialog.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0002\u0018\u00002\u00020\u0001B1\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0007\u0010\bR(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR(\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\n\u001a\u0004\b\t\u0010\f\"\u0004\b\u0010\u0010\u000eR(\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\n\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0011\u0010\u000e¨\u0006\u0012"}, m122960d2 = {"Lcom/facebook/login/DeviceAuthDialog$b;", "", "", "", "grantedPermissions", "declinedPermissions", "expiredPermissions", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/List;", "setGrantedPermissions", "(Ljava/util/List;)V", "b", "setDeclinedPermissions", "setExpiredPermissions", "facebook-common_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: com.facebook.login.DeviceAuthDialog$b */
    public static final class C18639b {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public List<String> grantedPermissions;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public List<String> declinedPermissions;

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public List<String> expiredPermissions;

        public C18639b(@NotNull List<String> grantedPermissions, @NotNull List<String> declinedPermissions, @NotNull List<String> expiredPermissions) {
            Intrinsics.checkNotNullParameter(grantedPermissions, "grantedPermissions");
            Intrinsics.checkNotNullParameter(declinedPermissions, "declinedPermissions");
            Intrinsics.checkNotNullParameter(expiredPermissions, "expiredPermissions");
            this.grantedPermissions = grantedPermissions;
            this.declinedPermissions = declinedPermissions;
            this.expiredPermissions = expiredPermissions;
        }

        @NotNull
        /* renamed from: a */
        public final List<String> m49061a() {
            return this.declinedPermissions;
        }

        @NotNull
        /* renamed from: b */
        public final List<String> m49062b() {
            return this.expiredPermissions;
        }

        @NotNull
        /* renamed from: c */
        public final List<String> m49063c() {
            return this.grantedPermissions;
        }
    }

    /* compiled from: DeviceAuthDialog.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"com/facebook/login/DeviceAuthDialog$c", "Landroid/app/Dialog;", "", "onBackPressed", "()V", "facebook-common_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: com.facebook.login.DeviceAuthDialog$c */
    public static final class DialogC18640c extends Dialog {
        public DialogC18640c(FragmentActivity fragmentActivity, int i14) {
            super(fragmentActivity, i14);
        }

        @Override // android.app.Dialog
        public void onBackPressed() {
            if (DeviceAuthDialog.this.m49045v()) {
                super.onBackPressed();
            }
        }
    }

    /* renamed from: F */
    public static final void m49019F(DeviceAuthDialog this$0, String accessToken, Date date, Date date2, C18593b0 response) throws JSONException, Resources.NotFoundException {
        DeviceAuthDialog deviceAuthDialog;
        JSONException jSONException;
        EnumSet<EnumC57563h0> enumSetM180026j;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(accessToken, "$accessToken");
        Intrinsics.checkNotNullParameter(response, "response");
        if (this$0.completed.get()) {
            return;
        }
        FacebookRequestError error = response.getError();
        if (error != null) {
            FacebookException exception = error.getException();
            if (exception == null) {
                exception = new FacebookException();
            }
            this$0.m49047y(exception);
            return;
        }
        try {
            JSONObject graphObject = response.getGraphObject();
            if (graphObject == null) {
                try {
                    graphObject = new JSONObject();
                } catch (JSONException e14) {
                    jSONException = e14;
                    deviceAuthDialog = this$0;
                    deviceAuthDialog.m49047y(new FacebookException(jSONException));
                    return;
                }
            }
            String string = graphObject.getString("id");
            Intrinsics.checkNotNullExpressionValue(string, "jsonObject.getString(\"id\")");
            C18639b c18639bM49060b = INSTANCE.m49060b(graphObject);
            String string2 = graphObject.getString("name");
            Intrinsics.checkNotNullExpressionValue(string2, "jsonObject.getString(\"name\")");
            RequestState requestState = this$0.currentRequestState;
            if (requestState != null) {
                C52305a c52305a = C52305a.f209427a;
                C52305a.m164482a(requestState.getUserCode());
            }
            C57583t c57583t = C57583t.f228915a;
            C57578p c57578pM180037f = C57583t.m180037f(C18749v.m49443m());
            Boolean boolValueOf = null;
            if (c57578pM180037f != null && (enumSetM180026j = c57578pM180037f.m180026j()) != null) {
                boolValueOf = Boolean.valueOf(enumSetM180026j.contains(EnumC57563h0.RequireConfirm));
            }
            if (!Intrinsics.m123810e(boolValueOf, Boolean.TRUE) || this$0.isRetry) {
                this$0.m49038p(string, c18639bM49060b, accessToken, date, date2);
            } else {
                this$0.isRetry = true;
                this$0.m49035U(string, c18639bM49060b, accessToken, string2, date, date2);
            }
        } catch (JSONException e15) {
            deviceAuthDialog = this$0;
            jSONException = e15;
        }
    }

    /* renamed from: Z */
    public static final void m49020Z(DeviceAuthDialog this$0, String userId, C18639b permissions, String accessToken, Date date, Date date2, DialogInterface dialogInterface, int i14) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(userId, "$userId");
        Intrinsics.checkNotNullParameter(permissions, "$permissions");
        Intrinsics.checkNotNullParameter(accessToken, "$accessToken");
        this$0.m49038p(userId, permissions, accessToken, date, date2);
    }

    /* renamed from: l0 */
    public static final void m49027l0(DeviceAuthDialog this$0, DialogInterface dialogInterface, int i14) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        View viewM49044t = this$0.m49044t(false);
        Dialog dialog = this$0.getDialog();
        if (dialog != null) {
            dialog.setContentView(viewM49044t);
        }
        LoginClient.Request request = this$0.request;
        if (request == null) {
            return;
        }
        this$0.m49042r0(request);
    }

    /* renamed from: n */
    public static final void m49029n(DeviceAuthDialog this$0, C18593b0 response) throws JSONException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(response, "response");
        if (this$0.completed.get()) {
            return;
        }
        FacebookRequestError error = response.getError();
        if (error == null) {
            try {
                JSONObject graphObject = response.getGraphObject();
                if (graphObject == null) {
                    graphObject = new JSONObject();
                }
                String string = graphObject.getString("access_token");
                Intrinsics.checkNotNullExpressionValue(string, "resultObject.getString(\"access_token\")");
                this$0.m49033B(string, graphObject.getLong("expires_in"), Long.valueOf(graphObject.optLong("data_access_expiration_time")));
                return;
            } catch (JSONException e14) {
                this$0.m49047y(new FacebookException(e14));
                return;
            }
        }
        int subErrorCode = error.getSubErrorCode();
        if (subErrorCode == f60670r || subErrorCode == 1349172) {
            this$0.m49037o0();
            return;
        }
        if (subErrorCode != 1349152) {
            if (subErrorCode == 1349173) {
                this$0.m49046w();
                return;
            }
            FacebookRequestError error2 = response.getError();
            FacebookException exception = error2 == null ? null : error2.getException();
            if (exception == null) {
                exception = new FacebookException();
            }
            this$0.m49047y(exception);
            return;
        }
        RequestState requestState = this$0.currentRequestState;
        if (requestState != null) {
            C52305a c52305a = C52305a.f209427a;
            C52305a.m164482a(requestState.getUserCode());
        }
        LoginClient.Request request = this$0.request;
        if (request != null) {
            this$0.m49042r0(request);
        } else {
            this$0.m49046w();
        }
    }

    /* renamed from: p0 */
    public static final void m49030p0(DeviceAuthDialog this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.m49034N();
    }

    /* renamed from: s0 */
    public static final void m49031s0(DeviceAuthDialog this$0, C18593b0 response) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(response, "response");
        if (this$0.isBeingDestroyed) {
            return;
        }
        if (response.getError() != null) {
            FacebookRequestError error = response.getError();
            FacebookException exception = error == null ? null : error.getException();
            if (exception == null) {
                exception = new FacebookException();
            }
            this$0.m49047y(exception);
            return;
        }
        JSONObject graphObject = response.getGraphObject();
        if (graphObject == null) {
            graphObject = new JSONObject();
        }
        RequestState requestState = new RequestState();
        try {
            requestState.m49055h(graphObject.getString("user_code"));
            requestState.m49054g(graphObject.getString(UniversalLoginWebViewClientViewModel.PARAM_KEY_CODE));
            requestState.m49052e(graphObject.getLong("interval"));
            this$0.m49040q0(requestState);
        } catch (JSONException e14) {
            this$0.m49047y(new FacebookException(e14));
        }
    }

    /* renamed from: u */
    public static final void m49032u(DeviceAuthDialog this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.m49046w();
    }

    /* renamed from: B */
    public final void m49033B(final String accessToken, long expiresIn, Long dataAccessExpirationTime) {
        Bundle bundle = new Bundle();
        bundle.putString("fields", "id,permissions,name");
        Date date = null;
        Date date2 = expiresIn != 0 ? new Date(new Date().getTime() + (expiresIn * 1000)) : null;
        if ((dataAccessExpirationTime == null || dataAccessExpirationTime.longValue() != 0) && dataAccessExpirationTime != null) {
            date = new Date(dataAccessExpirationTime.longValue() * 1000);
        }
        final Date date3 = date;
        final Date date4 = date2;
        GraphRequest graphRequestM48786x = GraphRequest.INSTANCE.m48786x(new AccessToken(accessToken, C18749v.m49443m(), "0", null, null, null, null, date2, null, date3, null, 1024, null), "me", new GraphRequest.InterfaceC18579b() { // from class: com.facebook.login.i
            @Override // com.facebook.GraphRequest.InterfaceC18579b
            /* renamed from: a */
            public final void mo3336a(C18593b0 c18593b0) throws JSONException, Resources.NotFoundException {
                DeviceAuthDialog.m49019F(this.f60800a, accessToken, date4, date3, c18593b0);
            }
        });
        graphRequestM48786x.m48719G(EnumC18597c0.GET);
        graphRequestM48786x.m48720H(bundle);
        graphRequestM48786x.m48726l();
    }

    /* renamed from: N */
    public final void m49034N() {
        RequestState requestState = this.currentRequestState;
        if (requestState != null) {
            requestState.m49053f(new Date().getTime());
        }
        this.currentGraphRequestPoll = m49043s().m48726l();
    }

    /* renamed from: U */
    public final void m49035U(final String userId, final C18639b permissions, final String accessToken, String name, final Date expirationTime, final Date dataAccessExpirationTime) throws Resources.NotFoundException {
        String string = getResources().getString(C18598R.string.com_facebook_smart_login_confirmation_title);
        Intrinsics.checkNotNullExpressionValue(string, "resources.getString(R.string.com_facebook_smart_login_confirmation_title)");
        String string2 = getResources().getString(C18598R.string.com_facebook_smart_login_confirmation_continue_as);
        Intrinsics.checkNotNullExpressionValue(string2, "resources.getString(R.string.com_facebook_smart_login_confirmation_continue_as)");
        String string3 = getResources().getString(C18598R.string.com_facebook_smart_login_confirmation_cancel);
        Intrinsics.checkNotNullExpressionValue(string3, "resources.getString(R.string.com_facebook_smart_login_confirmation_cancel)");
        StringCompanionObject stringCompanionObject = StringCompanionObject.f160334a;
        String str = String.format(string2, Arrays.copyOf(new Object[]{name}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "java.lang.String.format(format, *args)");
        AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
        builder.setMessage(string).setCancelable(true).setNegativeButton(str, new DialogInterface.OnClickListener() { // from class: com.facebook.login.j
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i14) {
                DeviceAuthDialog.m49020Z(this.f60804d, userId, permissions, accessToken, expirationTime, dataAccessExpirationTime, dialogInterface, i14);
            }
        }).setPositiveButton(string3, new DialogInterface.OnClickListener() { // from class: com.facebook.login.k
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i14) {
                DeviceAuthDialog.m49027l0(this.f60810d, dialogInterface, i14);
            }
        });
        builder.create().show();
    }

    /* renamed from: o */
    public Map<String, String> m49036o() {
        return null;
    }

    /* renamed from: o0 */
    public final void m49037o0() {
        RequestState requestState = this.currentRequestState;
        Long lValueOf = requestState == null ? null : Long.valueOf(requestState.getInterval());
        if (lValueOf != null) {
            this.scheduledPoll = DeviceAuthMethodHandler.INSTANCE.m49073a().schedule(new Runnable() { // from class: com.facebook.login.f
                @Override // java.lang.Runnable
                public final void run() {
                    DeviceAuthDialog.m49030p0(this.f60797d);
                }
            }, lValueOf.longValue(), TimeUnit.SECONDS);
        }
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC4017l
    @NotNull
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        DialogC18640c dialogC18640c = new DialogC18640c(requireActivity(), C18598R.style.com_facebook_auth_dialog);
        dialogC18640c.setContentView(m49044t(C52305a.m164485e() && !this.isRetry));
        return dialogC18640c;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(@NotNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        RequestState requestState;
        LoginClient loginClientM49242n;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewOnCreateView = super.onCreateView(inflater, container, savedInstanceState);
        C18687s c18687s = (C18687s) ((FacebookActivity) requireActivity()).getCurrentFragment();
        LoginMethodHandler loginMethodHandlerM49103j = null;
        if (c18687s != null && (loginClientM49242n = c18687s.m49242n()) != null) {
            loginMethodHandlerM49103j = loginClientM49242n.m49103j();
        }
        this.deviceAuthMethodHandler = (DeviceAuthMethodHandler) loginMethodHandlerM49103j;
        if (savedInstanceState == null || (requestState = (RequestState) savedInstanceState.getParcelable("request_state")) == null) {
            return viewOnCreateView;
        }
        m49040q0(requestState);
        return viewOnCreateView;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC4017l, androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.isBeingDestroyed = true;
        this.completed.set(true);
        super.onDestroyView();
        AsyncTaskC18753z asyncTaskC18753z = this.currentGraphRequestPoll;
        if (asyncTaskC18753z != null) {
            asyncTaskC18753z.cancel(true);
        }
        ScheduledFuture<?> scheduledFuture = this.scheduledPoll;
        if (scheduledFuture == null) {
            return;
        }
        scheduledFuture.cancel(true);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC4017l, android.content.DialogInterface.OnDismissListener
    public void onDismiss(@NotNull DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        if (this.isBeingDestroyed) {
            return;
        }
        m49046w();
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC4017l, androidx.fragment.app.Fragment
    public void onSaveInstanceState(@NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        if (this.currentRequestState != null) {
            outState.putParcelable("request_state", this.currentRequestState);
        }
    }

    /* renamed from: p */
    public final void m49038p(String userId, C18639b permissions, String accessToken, Date expirationTime, Date dataAccessExpirationTime) {
        DeviceAuthMethodHandler deviceAuthMethodHandler = this.deviceAuthMethodHandler;
        if (deviceAuthMethodHandler != null) {
            deviceAuthMethodHandler.m49069x(accessToken, C18749v.m49443m(), userId, permissions.m49063c(), permissions.m49061a(), permissions.m49062b(), EnumC18606g.DEVICE_AUTH, expirationTime, null, dataAccessExpirationTime);
        }
        Dialog dialog = getDialog();
        if (dialog == null) {
            return;
        }
        dialog.dismiss();
    }

    @NotNull
    /* renamed from: q */
    public String m49039q() {
        return C57571l0.m179993b() + '|' + C57571l0.m179994c();
    }

    /* renamed from: q0 */
    public final void m49040q0(RequestState currentRequestState) {
        this.currentRequestState = currentRequestState;
        TextView textView = this.confirmationCode;
        if (textView == null) {
            Intrinsics.m123828w("confirmationCode");
            throw null;
        }
        textView.setText(currentRequestState.getUserCode());
        C52305a c52305a = C52305a.f209427a;
        BitmapDrawable bitmapDrawable = new BitmapDrawable(getResources(), C52305a.m164483c(currentRequestState.getAuthorizationUri()));
        TextView textView2 = this.instructions;
        if (textView2 == null) {
            Intrinsics.m123828w("instructions");
            throw null;
        }
        textView2.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, bitmapDrawable, (Drawable) null, (Drawable) null);
        TextView textView3 = this.confirmationCode;
        if (textView3 == null) {
            Intrinsics.m123828w("confirmationCode");
            throw null;
        }
        textView3.setVisibility(0);
        View view = this.progressBar;
        if (view == null) {
            Intrinsics.m123828w("progressBar");
            throw null;
        }
        view.setVisibility(8);
        if (!this.isRetry && C52305a.m164486f(currentRequestState.getUserCode())) {
            new C85456c0(getContext()).m268496f("fb_smart_login_service");
        }
        if (currentRequestState.m49056i()) {
            m49037o0();
        } else {
            m49034N();
        }
    }

    /* renamed from: r */
    public int m49041r(boolean isSmartLogin) {
        return isSmartLogin ? C18598R.layout.com_facebook_smart_device_dialog_fragment : C18598R.layout.com_facebook_device_auth_dialog_fragment;
    }

    /* renamed from: r0 */
    public void m49042r0(@NotNull LoginClient.Request request) {
        Intrinsics.checkNotNullParameter(request, "request");
        this.request = request;
        Bundle bundle = new Bundle();
        bundle.putString("scope", TextUtils.join(",", request.m49133p()));
        C57569k0 c57569k0 = C57569k0.f228819a;
        C57569k0.m179940l0(bundle, "redirect_uri", request.getDeviceRedirectUriString());
        C57569k0.m179940l0(bundle, "target_user_id", request.getDeviceAuthTargetUserId());
        bundle.putString("access_token", m49039q());
        C52305a c52305a = C52305a.f209427a;
        Map<String, String> mapM49036o = m49036o();
        bundle.putString("device_info", C52305a.m164484d(mapM49036o == null ? null : C41077t.m123589B(mapM49036o)));
        GraphRequest.INSTANCE.m48756B(null, f60668p, bundle, new GraphRequest.InterfaceC18579b() { // from class: com.facebook.login.h
            @Override // com.facebook.GraphRequest.InterfaceC18579b
            /* renamed from: a */
            public final void mo3336a(C18593b0 c18593b0) {
                DeviceAuthDialog.m49031s0(this.f60799a, c18593b0);
            }
        }).m48726l();
    }

    /* renamed from: s */
    public final GraphRequest m49043s() {
        Bundle bundle = new Bundle();
        RequestState requestState = this.currentRequestState;
        bundle.putString(UniversalLoginWebViewClientViewModel.PARAM_KEY_CODE, requestState == null ? null : requestState.getRequestCode());
        bundle.putString("access_token", m49039q());
        return GraphRequest.INSTANCE.m48756B(null, f60669q, bundle, new GraphRequest.InterfaceC18579b() { // from class: com.facebook.login.g
            @Override // com.facebook.GraphRequest.InterfaceC18579b
            /* renamed from: a */
            public final void mo3336a(C18593b0 c18593b0) throws JSONException {
                DeviceAuthDialog.m49029n(this.f60798a, c18593b0);
            }
        });
    }

    @NotNull
    /* renamed from: t */
    public View m49044t(boolean isSmartLogin) {
        LayoutInflater layoutInflater = requireActivity().getLayoutInflater();
        Intrinsics.checkNotNullExpressionValue(layoutInflater, "requireActivity().layoutInflater");
        View viewInflate = layoutInflater.inflate(m49041r(isSmartLogin), (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflater.inflate(getLayoutResId(isSmartLogin), null)");
        View viewFindViewById = viewInflate.findViewById(C18598R.id.progress_bar);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "view.findViewById(R.id.progress_bar)");
        this.progressBar = viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(C18598R.id.confirmation_code);
        if (viewFindViewById2 == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.widget.TextView");
        }
        this.confirmationCode = (TextView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(C18598R.id.cancel_button);
        if (viewFindViewById3 == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.widget.Button");
        }
        ((Button) viewFindViewById3).setOnClickListener(new View.OnClickListener() { // from class: com.facebook.login.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DeviceAuthDialog.m49032u(this.f60796d, view);
            }
        });
        View viewFindViewById4 = viewInflate.findViewById(C18598R.id.com_facebook_device_auth_instructions);
        if (viewFindViewById4 == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.widget.TextView");
        }
        TextView textView = (TextView) viewFindViewById4;
        this.instructions = textView;
        textView.setText(Html.fromHtml(getString(C18598R.string.com_facebook_device_auth_instructions)));
        return viewInflate;
    }

    /* renamed from: v */
    public boolean m49045v() {
        return true;
    }

    /* renamed from: w */
    public void m49046w() {
        if (this.completed.compareAndSet(false, true)) {
            RequestState requestState = this.currentRequestState;
            if (requestState != null) {
                C52305a c52305a = C52305a.f209427a;
                C52305a.m164482a(requestState.getUserCode());
            }
            DeviceAuthMethodHandler deviceAuthMethodHandler = this.deviceAuthMethodHandler;
            if (deviceAuthMethodHandler != null) {
                deviceAuthMethodHandler.m49067u();
            }
            Dialog dialog = getDialog();
            if (dialog == null) {
                return;
            }
            dialog.dismiss();
        }
    }

    /* renamed from: y */
    public void m49047y(@NotNull FacebookException ex4) {
        Intrinsics.checkNotNullParameter(ex4, "ex");
        if (this.completed.compareAndSet(false, true)) {
            RequestState requestState = this.currentRequestState;
            if (requestState != null) {
                C52305a c52305a = C52305a.f209427a;
                C52305a.m164482a(requestState.getUserCode());
            }
            DeviceAuthMethodHandler deviceAuthMethodHandler = this.deviceAuthMethodHandler;
            if (deviceAuthMethodHandler != null) {
                deviceAuthMethodHandler.m49068w(ex4);
            }
            Dialog dialog = getDialog();
            if (dialog == null) {
                return;
            }
            dialog.dismiss();
        }
    }
}
