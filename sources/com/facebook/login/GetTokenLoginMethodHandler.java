package com.facebook.login;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.facebook.C18749v;
import com.facebook.EnumC18606g;
import com.facebook.FacebookException;
import com.facebook.login.LoginClient;
import com.facebook.login.LoginMethodHandler;
import com.google.android.gms.common.Scopes;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41081x;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import oi3.AbstractServiceConnectionC57557e0;
import oi3.C57569k0;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: GetTokenLoginMethodHandler.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u0000 #2\u00020\u0001:\u0001\nB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0013\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0015\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0015\u0010\u0014J\u001d\u0010\u0016\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0016\u0010\u0014J\u000f\u0010\u0017\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001a\u0010\"\u001a\u00020\u001d8\u0016X\u0096D¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!¨\u0006$"}, m122960d2 = {"Lcom/facebook/login/GetTokenLoginMethodHandler;", "Lcom/facebook/login/LoginMethodHandler;", "Lcom/facebook/login/LoginClient;", "loginClient", "<init>", "(Lcom/facebook/login/LoginClient;)V", "Landroid/os/Parcel;", "source", "(Landroid/os/Parcel;)V", "", "b", "()V", "Lcom/facebook/login/LoginClient$Request;", ReqResponseLog.KEY_REQUEST, "", "q", "(Lcom/facebook/login/LoginClient$Request;)I", "Landroid/os/Bundle;", "result", "t", "(Lcom/facebook/login/LoginClient$Request;Landroid/os/Bundle;)V", "u", "s", "describeContents", "()I", "Lcom/facebook/login/l;", "g", "Lcom/facebook/login/l;", "getTokenClient", "", "h", "Ljava/lang/String;", PhoneLaunchActivity.TAG, "()Ljava/lang/String;", "nameForLogging", "i", "facebook-common_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* loaded from: classes9.dex */
public final class GetTokenLoginMethodHandler extends LoginMethodHandler {

    /* renamed from: g, reason: from kotlin metadata */
    public C18681l getTokenClient;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final String nameForLogging;

    @JvmField
    @NotNull
    public static final Parcelable.Creator<GetTokenLoginMethodHandler> CREATOR = new C18643a();

    /* compiled from: GetTokenLoginMethodHandler.kt */
    @Metadata(m122959d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"com/facebook/login/GetTokenLoginMethodHandler$a", "Landroid/os/Parcelable$Creator;", "Lcom/facebook/login/GetTokenLoginMethodHandler;", "Landroid/os/Parcel;", "source", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/os/Parcel;)Lcom/facebook/login/GetTokenLoginMethodHandler;", "", "size", "", "b", "(I)[Lcom/facebook/login/GetTokenLoginMethodHandler;", "facebook-common_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: com.facebook.login.GetTokenLoginMethodHandler$a */
    public static final class C18643a implements Parcelable.Creator<GetTokenLoginMethodHandler> {
        @Override // android.os.Parcelable.Creator
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public GetTokenLoginMethodHandler createFromParcel(@NotNull Parcel source) {
            Intrinsics.checkNotNullParameter(source, "source");
            return new GetTokenLoginMethodHandler(source);
        }

        @Override // android.os.Parcelable.Creator
        @NotNull
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public GetTokenLoginMethodHandler[] newArray(int size) {
            return new GetTokenLoginMethodHandler[size];
        }
    }

    /* compiled from: GetTokenLoginMethodHandler.kt */
    @Metadata(m122959d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\t\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"com/facebook/login/GetTokenLoginMethodHandler$c", "Loi3/k0$a;", "Lorg/json/JSONObject;", "userInfo", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lorg/json/JSONObject;)V", "Lcom/facebook/FacebookException;", "error", "b", "(Lcom/facebook/FacebookException;)V", "facebook-common_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: com.facebook.login.GetTokenLoginMethodHandler$c */
    public static final class C18645c implements C57569k0.a {

        /* renamed from: a */
        public final /* synthetic */ Bundle f60698a;

        /* renamed from: b */
        public final /* synthetic */ GetTokenLoginMethodHandler f60699b;

        /* renamed from: c */
        public final /* synthetic */ LoginClient.Request f60700c;

        public C18645c(Bundle bundle, GetTokenLoginMethodHandler getTokenLoginMethodHandler, LoginClient.Request request) {
            this.f60698a = bundle;
            this.f60699b = getTokenLoginMethodHandler;
            this.f60700c = request;
        }

        @Override // oi3.C57569k0.a
        /* renamed from: a */
        public void mo48808a(JSONObject userInfo) throws NumberFormatException {
            try {
                this.f60698a.putString("com.facebook.platform.extra.USER_ID", userInfo == null ? null : userInfo.getString("id"));
                this.f60699b.m49079u(this.f60700c, this.f60698a);
            } catch (JSONException e14) {
                this.f60699b.m49162d().m49099f(LoginClient.Result.Companion.m49148d(LoginClient.Result.INSTANCE, this.f60699b.m49162d().getPendingRequest(), "Caught exception", e14.getMessage(), null, 8, null));
            }
        }

        @Override // oi3.C57569k0.a
        /* renamed from: b */
        public void mo48809b(FacebookException error) {
            this.f60699b.m49162d().m49099f(LoginClient.Result.Companion.m49148d(LoginClient.Result.INSTANCE, this.f60699b.m49162d().getPendingRequest(), "Caught exception", error == null ? null : error.getMessage(), null, 8, null));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetTokenLoginMethodHandler(@NotNull LoginClient loginClient) {
        super(loginClient);
        Intrinsics.checkNotNullParameter(loginClient, "loginClient");
        this.nameForLogging = "get_token";
    }

    /* renamed from: w */
    public static final void m49075w(GetTokenLoginMethodHandler this$0, LoginClient.Request request, Bundle bundle) throws NumberFormatException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(request, "$request");
        this$0.m49078t(request, bundle);
    }

    @Override // com.facebook.login.LoginMethodHandler
    /* renamed from: b */
    public void mo49076b() {
        C18681l c18681l = this.getTokenClient;
        if (c18681l == null) {
            return;
        }
        c18681l.m179858b();
        c18681l.m179862g(null);
        this.getTokenClient = null;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.facebook.login.LoginMethodHandler
    @NotNull
    /* renamed from: f, reason: from getter */
    public String getNameForLogging() {
        return this.nameForLogging;
    }

    @Override // com.facebook.login.LoginMethodHandler
    /* renamed from: q */
    public int mo49014q(@NotNull final LoginClient.Request request) {
        Intrinsics.checkNotNullParameter(request, "request");
        Context contextM49102i = m49162d().m49102i();
        if (contextM49102i == null) {
            contextM49102i = C18749v.m49442l();
        }
        C18681l c18681l = new C18681l(contextM49102i, request);
        this.getTokenClient = c18681l;
        if (Intrinsics.m123810e(Boolean.valueOf(c18681l.m179863h()), Boolean.FALSE)) {
            return 0;
        }
        m49162d().m49111t();
        AbstractServiceConnectionC57557e0.b bVar = new AbstractServiceConnectionC57557e0.b() { // from class: com.facebook.login.m
            @Override // oi3.AbstractServiceConnectionC57557e0.b
            /* renamed from: a */
            public final void mo49222a(Bundle bundle) throws NumberFormatException {
                GetTokenLoginMethodHandler.m49075w(this.f60811a, request, bundle);
            }
        };
        C18681l c18681l2 = this.getTokenClient;
        if (c18681l2 == null) {
            return 1;
        }
        c18681l2.m179862g(bVar);
        return 1;
    }

    /* renamed from: s */
    public final void m49077s(@NotNull LoginClient.Request request, @NotNull Bundle result) throws NumberFormatException {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(result, "result");
        String string = result.getString("com.facebook.platform.extra.USER_ID");
        if (string != null && string.length() != 0) {
            m49079u(request, result);
            return;
        }
        m49162d().m49111t();
        String string2 = result.getString("com.facebook.platform.extra.ACCESS_TOKEN");
        if (string2 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        C57569k0 c57569k0 = C57569k0.f228819a;
        C57569k0.m179903D(string2, new C18645c(result, this, request));
    }

    /* renamed from: t */
    public final void m49078t(@NotNull LoginClient.Request request, Bundle result) throws NumberFormatException {
        Intrinsics.checkNotNullParameter(request, "request");
        C18681l c18681l = this.getTokenClient;
        if (c18681l != null) {
            c18681l.m179862g(null);
        }
        this.getTokenClient = null;
        m49162d().m49112u();
        if (result != null) {
            List stringArrayList = result.getStringArrayList("com.facebook.platform.extra.PERMISSIONS");
            if (stringArrayList == null) {
                stringArrayList = C41063f.m123527n();
            }
            Set<String> setM49133p = request.m49133p();
            if (setM49133p == null) {
                setM49133p = C41081x.m123629e();
            }
            String string = result.getString("com.facebook.platform.extra.ID_TOKEN");
            if (setM49133p.contains(Scopes.OPEN_ID) && (string == null || string.length() == 0)) {
                m49162d().m49092F();
                return;
            }
            if (stringArrayList.containsAll(setM49133p)) {
                m49077s(request, result);
                return;
            }
            HashSet hashSet = new HashSet();
            for (String str : setM49133p) {
                if (!stringArrayList.contains(str)) {
                    hashSet.add(str);
                }
            }
            if (!hashSet.isEmpty()) {
                m49160a("new_permissions", TextUtils.join(",", hashSet));
            }
            request.m49141z(hashSet);
        }
        m49162d().m49092F();
    }

    /* renamed from: u */
    public final void m49079u(@NotNull LoginClient.Request request, @NotNull Bundle result) throws NumberFormatException {
        LoginClient.Result resultM49148d;
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(result, "result");
        try {
            LoginMethodHandler.Companion companion = LoginMethodHandler.INSTANCE;
            resultM49148d = LoginClient.Result.INSTANCE.m49150b(request, companion.m49168a(result, EnumC18606g.FACEBOOK_APPLICATION_SERVICE, request.getApplicationId()), companion.m49170c(result, request.getNonce()));
        } catch (FacebookException e14) {
            resultM49148d = LoginClient.Result.Companion.m49148d(LoginClient.Result.INSTANCE, m49162d().getPendingRequest(), null, e14.getMessage(), null, 8, null);
        }
        m49162d().m49100g(resultM49148d);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetTokenLoginMethodHandler(@NotNull Parcel source) {
        super(source);
        Intrinsics.checkNotNullParameter(source, "source");
        this.nameForLogging = "get_token";
    }
}
