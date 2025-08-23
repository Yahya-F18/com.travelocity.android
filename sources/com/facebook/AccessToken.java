package com.facebook;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.facebook.C18601d0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import oi3.C57569k0;
import oi3.C57571l0;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: AccessToken.kt */
@Metadata(m122959d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\"\n\u0002\b\u0018\u0018\u0000 ?2\u00020\u0001:\u0002\u001cHB\u008b\u0001\b\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0010\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u0006\u0012\u0010\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u0006\u0012\u0010\u0010\t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0011\u0010\u0012B\u0011\b\u0010\u0012\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0011\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001b\u0010\u001c\u001a\u00020\u001b2\n\u0010\u001a\u001a\u00060\u0018j\u0002`\u0019H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010\u001f\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0002H\u0016¢\u0006\u0004\b!\u0010\u0017J\u001a\u0010%\u001a\u00020$2\b\u0010#\u001a\u0004\u0018\u00010\"H\u0096\u0002¢\u0006\u0004\b%\u0010&J\u000f\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b(\u0010)J\u000f\u0010+\u001a\u00020*H\u0000¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020'H\u0016¢\u0006\u0004\b-\u0010)J\u001f\u00100\u001a\u00020\u001b2\u0006\u0010.\u001a\u00020\u00132\u0006\u0010/\u001a\u00020'H\u0016¢\u0006\u0004\b0\u00101R\u0017\u00106\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u001f\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u0002078\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R\u001f\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u0002078\u0006¢\u0006\f\n\u0004\b<\u00109\u001a\u0004\b<\u0010;R\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u0002078\u0006¢\u0006\f\n\u0004\b=\u00109\u001a\u0004\b=\u0010;R\u0017\u0010@\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b4\u0010>\u001a\u0004\b?\u0010\u0017R\u0017\u0010E\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010DR\u0017\u0010G\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\bF\u00103\u001a\u0004\bF\u00105R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b:\u0010>\u001a\u0004\bH\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bI\u0010>\u001a\u0004\bJ\u0010\u0017R\u0017\u0010\u000f\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\bK\u00103\u001a\u0004\b8\u00105R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bC\u0010>\u001a\u0004\bA\u0010\u0017R\u0011\u0010N\u001a\u00020$8F¢\u0006\u0006\u001a\u0004\bL\u0010M¨\u0006O"}, m122960d2 = {"Lcom/facebook/AccessToken;", "Landroid/os/Parcelable;", "", "accessToken", "applicationId", "userId", "", "permissions", "declinedPermissions", "expiredPermissions", "Lcom/facebook/g;", "accessTokenSource", "Ljava/util/Date;", "expirationTime", "lastRefreshTime", "dataAccessExpirationTime", "graphDomain", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Collection;Ljava/util/Collection;Ljava/util/Collection;Lcom/facebook/g;Ljava/util/Date;Ljava/util/Date;Ljava/util/Date;Ljava/lang/String;)V", "Landroid/os/Parcel;", "parcel", "(Landroid/os/Parcel;)V", "s", "()Ljava/lang/String;", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "builder", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/StringBuilder;)V", "tokenSource", "b", "(Lcom/facebook/g;Ljava/lang/String;)Lcom/facebook/g;", "toString", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Lorg/json/JSONObject;", "r", "()Lorg/json/JSONObject;", "describeContents", "dest", "flags", "writeToParcel", "(Landroid/os/Parcel;I)V", "d", "Ljava/util/Date;", "h", "()Ljava/util/Date;", "expires", "", "e", "Ljava/util/Set;", "k", "()Ljava/util/Set;", PhoneLaunchActivity.TAG, "g", "Ljava/lang/String;", "o", "token", "i", "Lcom/facebook/g;", "n", "()Lcom/facebook/g;", "source", "j", "lastRefresh", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "l", "p", "m", "q", "()Z", "isExpired", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* loaded from: classes7.dex */
public final class AccessToken implements Parcelable {

    @JvmField
    @NotNull
    public static final Parcelable.Creator<AccessToken> CREATOR;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: p */
    @NotNull
    public static final Date f60360p;

    /* renamed from: q */
    @NotNull
    public static final Date f60361q;

    /* renamed from: r */
    @NotNull
    public static final Date f60362r;

    /* renamed from: s */
    @NotNull
    public static final EnumC18606g f60363s;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Date expires;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Set<String> permissions;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final Set<String> declinedPermissions;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final Set<String> expiredPermissions;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final String token;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final EnumC18606g source;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Date lastRefresh;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final String applicationId;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final String userId;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final Date dataAccessExpirationTime;

    /* renamed from: n, reason: from kotlin metadata */
    public final String graphDomain;

    /* compiled from: AccessToken.kt */
    @Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\t\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H&¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lcom/facebook/AccessToken$a;", "", "Lcom/facebook/AccessToken;", "accessToken", "", "OnTokenRefreshed", "(Lcom/facebook/AccessToken;)V", "Lcom/facebook/FacebookException;", "exception", "OnTokenRefreshFailed", "(Lcom/facebook/FacebookException;)V", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: com.facebook.AccessToken$a */
    public interface InterfaceC18548a {
        void OnTokenRefreshFailed(FacebookException exception);

        void OnTokenRefreshed(AccessToken accessToken);
    }

    /* compiled from: AccessToken.kt */
    @Metadata(m122959d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"com/facebook/AccessToken$b", "Landroid/os/Parcelable$Creator;", "Lcom/facebook/AccessToken;", "Landroid/os/Parcel;", "source", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/os/Parcel;)Lcom/facebook/AccessToken;", "", "size", "", "b", "(I)[Lcom/facebook/AccessToken;", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: com.facebook.AccessToken$b */
    public static final class C18549b implements Parcelable.Creator<AccessToken> {
        @Override // android.os.Parcelable.Creator
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AccessToken createFromParcel(@NotNull Parcel source) {
            Intrinsics.checkNotNullParameter(source, "source");
            return new AccessToken(source);
        }

        @Override // android.os.Parcelable.Creator
        @NotNull
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AccessToken[] newArray(int size) {
            return new AccessToken[size];
        }
    }

    /* compiled from: AccessToken.kt */
    @Metadata(m122959d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000e\u0010\u0003J\u0019\u0010\u0011\u001a\u00020\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0017\u001a\u00020\u0016H\u0001¢\u0006\u0004\b\u0018\u0010\u0019J)\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u001c2\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u001fH\u0001¢\u0006\u0004\b!\u0010\"R\u0014\u0010#\u001a\u00020\u001a8\u0006X\u0086T¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010%\u001a\u00020\u001a8\u0002X\u0082T¢\u0006\u0006\n\u0004\b%\u0010$R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00040&8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010*\u001a\u00020)8\u0002X\u0082T¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010,\u001a\u00020\u001a8\u0006X\u0086T¢\u0006\u0006\n\u0004\b,\u0010$R\u0014\u0010-\u001a\u00020\u001a8\u0002X\u0082T¢\u0006\u0006\n\u0004\b-\u0010$R\u0014\u0010/\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u00102\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u00104\u001a\u00020\u001a8\u0006X\u0086T¢\u0006\u0006\n\u0004\b4\u0010$R\u0014\u00105\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00103R\u0014\u00106\u001a\u00020\u001a8\u0002X\u0082T¢\u0006\u0006\n\u0004\b6\u0010$R\u0014\u00107\u001a\u00020\u001a8\u0002X\u0082T¢\u0006\u0006\n\u0004\b7\u0010$R\u0014\u00108\u001a\u00020\u001a8\u0006X\u0086T¢\u0006\u0006\n\u0004\b8\u0010$R\u0014\u00109\u001a\u00020\u001a8\u0006X\u0086T¢\u0006\u0006\n\u0004\b9\u0010$R\u0014\u0010:\u001a\u00020\u001a8\u0002X\u0082T¢\u0006\u0006\n\u0004\b:\u0010$R\u0014\u0010;\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u00103R\u0014\u0010<\u001a\u00020\u001a8\u0002X\u0082T¢\u0006\u0006\n\u0004\b<\u0010$R\u0014\u0010=\u001a\u00020\u001a8\u0002X\u0082T¢\u0006\u0006\n\u0004\b=\u0010$R\u0014\u0010>\u001a\u00020\u001a8\u0002X\u0082T¢\u0006\u0006\n\u0004\b>\u0010$R\u0014\u0010?\u001a\u00020\u001a8\u0006X\u0086T¢\u0006\u0006\n\u0004\b?\u0010$R\u0014\u0010@\u001a\u00020\u001a8\u0002X\u0082T¢\u0006\u0006\n\u0004\b@\u0010$¨\u0006A"}, m122960d2 = {"Lcom/facebook/AccessToken$c;", "", "<init>", "()V", "Lcom/facebook/AccessToken;", "e", "()Lcom/facebook/AccessToken;", "accessToken", "", "i", "(Lcom/facebook/AccessToken;)V", "", "g", "()Z", "d", "Lcom/facebook/AccessToken$a;", "callback", "h", "(Lcom/facebook/AccessToken$a;)V", "current", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/facebook/AccessToken;)Lcom/facebook/AccessToken;", "Landroid/os/Bundle;", "bundle", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroid/os/Bundle;)Lcom/facebook/AccessToken;", "", Element.JSON_PROPERTY_KEY, "", PhoneLaunchActivity.TAG, "(Landroid/os/Bundle;Ljava/lang/String;)Ljava/util/List;", "Lorg/json/JSONObject;", "jsonObject", "b", "(Lorg/json/JSONObject;)Lcom/facebook/AccessToken;", "ACCESS_TOKEN_KEY", "Ljava/lang/String;", "APPLICATION_ID_KEY", "Landroid/os/Parcelable$Creator;", "CREATOR", "Landroid/os/Parcelable$Creator;", "", "CURRENT_JSON_FORMAT", "I", "DATA_ACCESS_EXPIRATION_TIME", "DECLINED_PERMISSIONS_KEY", "Lcom/facebook/g;", "DEFAULT_ACCESS_TOKEN_SOURCE", "Lcom/facebook/g;", "Ljava/util/Date;", "DEFAULT_EXPIRATION_TIME", "Ljava/util/Date;", "DEFAULT_GRAPH_DOMAIN", "DEFAULT_LAST_REFRESH_TIME", "EXPIRED_PERMISSIONS_KEY", "EXPIRES_AT_KEY", "EXPIRES_IN_KEY", "GRAPH_DOMAIN", "LAST_REFRESH_KEY", "MAX_DATE", "PERMISSIONS_KEY", "SOURCE_KEY", "TOKEN_KEY", "USER_ID_KEY", "VERSION_KEY", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: com.facebook.AccessToken$c, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final AccessToken m48646a(@NotNull AccessToken current) {
            Intrinsics.checkNotNullParameter(current, "current");
            return new AccessToken(current.getToken(), current.getApplicationId(), current.getUserId(), current.m48637k(), current.m48632f(), current.m48633g(), current.getSource(), new Date(), new Date(), current.getDataAccessExpirationTime(), null, 1024, null);
        }

        @JvmStatic
        @NotNull
        /* renamed from: b */
        public final AccessToken m48647b(@NotNull JSONObject jsonObject) throws JSONException {
            Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
            if (jsonObject.getInt("version") > 1) {
                throw new FacebookException("Unknown AccessToken serialization format.");
            }
            String token = jsonObject.getString("token");
            Date date = new Date(jsonObject.getLong("expires_at"));
            JSONArray permissionsArray = jsonObject.getJSONArray("permissions");
            JSONArray declinedPermissionsArray = jsonObject.getJSONArray("declined_permissions");
            JSONArray jSONArrayOptJSONArray = jsonObject.optJSONArray("expired_permissions");
            Date date2 = new Date(jsonObject.getLong("last_refresh"));
            String string = jsonObject.getString("source");
            Intrinsics.checkNotNullExpressionValue(string, "jsonObject.getString(SOURCE_KEY)");
            EnumC18606g enumC18606gValueOf = EnumC18606g.valueOf(string);
            String applicationId = jsonObject.getString("application_id");
            String userId = jsonObject.getString("user_id");
            Date date3 = new Date(jsonObject.optLong("data_access_expiration_time", 0L));
            String strOptString = jsonObject.optString("graph_domain", null);
            Intrinsics.checkNotNullExpressionValue(token, "token");
            Intrinsics.checkNotNullExpressionValue(applicationId, "applicationId");
            Intrinsics.checkNotNullExpressionValue(userId, "userId");
            C57569k0 c57569k0 = C57569k0.f228819a;
            Intrinsics.checkNotNullExpressionValue(permissionsArray, "permissionsArray");
            List<String> listM179924b0 = C57569k0.m179924b0(permissionsArray);
            Intrinsics.checkNotNullExpressionValue(declinedPermissionsArray, "declinedPermissionsArray");
            return new AccessToken(token, applicationId, userId, listM179924b0, C57569k0.m179924b0(declinedPermissionsArray), jSONArrayOptJSONArray == null ? new ArrayList() : C57569k0.m179924b0(jSONArrayOptJSONArray), enumC18606gValueOf, date, date2, date3, strOptString);
        }

        @JvmStatic
        /* renamed from: c */
        public final AccessToken m48648c(@NotNull Bundle bundle) throws JSONException {
            String string;
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            List<String> listM48651f = m48651f(bundle, "com.facebook.TokenCachingStrategy.Permissions");
            List<String> listM48651f2 = m48651f(bundle, "com.facebook.TokenCachingStrategy.DeclinedPermissions");
            List<String> listM48651f3 = m48651f(bundle, "com.facebook.TokenCachingStrategy.ExpiredPermissions");
            C18601d0.Companion aVar = C18601d0.INSTANCE;
            String strM48858a = aVar.m48858a(bundle);
            if (C57569k0.m179918X(strM48858a)) {
                strM48858a = C18749v.m49443m();
            }
            String str = strM48858a;
            String strM48863f = aVar.m48863f(bundle);
            if (strM48863f == null) {
                return null;
            }
            JSONObject jSONObjectM179929f = C57569k0.m179929f(strM48863f);
            if (jSONObjectM179929f == null) {
                string = null;
            } else {
                try {
                    string = jSONObjectM179929f.getString("id");
                } catch (JSONException unused) {
                    return null;
                }
            }
            if (str == null || string == null) {
                return null;
            }
            return new AccessToken(strM48863f, str, string, listM48651f, listM48651f2, listM48651f3, aVar.m48862e(bundle), aVar.m48860c(bundle), aVar.m48861d(bundle), null, null, 1024, null);
        }

        @JvmStatic
        /* renamed from: d */
        public final void m48649d() {
            AccessToken accessTokenM48878i = C18604f.INSTANCE.m48891e().getCurrentAccessTokenField();
            if (accessTokenM48878i != null) {
                m48654i(m48646a(accessTokenM48878i));
            }
        }

        @JvmStatic
        /* renamed from: e */
        public final AccessToken m48650e() {
            return C18604f.INSTANCE.m48891e().getCurrentAccessTokenField();
        }

        @JvmStatic
        @NotNull
        /* renamed from: f */
        public final List<String> m48651f(@NotNull Bundle bundle, String key) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            ArrayList<String> stringArrayList = bundle.getStringArrayList(key);
            if (stringArrayList == null) {
                return C41063f.m123527n();
            }
            List<String> listUnmodifiableList = Collections.unmodifiableList(new ArrayList(stringArrayList));
            Intrinsics.checkNotNullExpressionValue(listUnmodifiableList, "{\n            Collections.unmodifiableList(ArrayList(originalPermissions))\n          }");
            return listUnmodifiableList;
        }

        @JvmStatic
        /* renamed from: g */
        public final boolean m48652g() {
            AccessToken accessTokenM48878i = C18604f.INSTANCE.m48891e().getCurrentAccessTokenField();
            return (accessTokenM48878i == null || accessTokenM48878i.m48641q()) ? false : true;
        }

        @JvmStatic
        /* renamed from: h */
        public final void m48653h(InterfaceC18548a callback) {
            C18604f.INSTANCE.m48891e().m48880k(callback);
        }

        @JvmStatic
        /* renamed from: i */
        public final void m48654i(AccessToken accessToken) {
            C18604f.INSTANCE.m48891e().m48883r(accessToken);
        }

        public Companion() {
        }
    }

    /* compiled from: AccessToken.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: com.facebook.AccessToken$d */
    public /* synthetic */ class C18551d {

        /* renamed from: a */
        public static final /* synthetic */ int[] f60375a;

        static {
            int[] iArr = new int[EnumC18606g.valuesCustom().length];
            iArr[EnumC18606g.FACEBOOK_APPLICATION_WEB.ordinal()] = 1;
            iArr[EnumC18606g.CHROME_CUSTOM_TAB.ordinal()] = 2;
            iArr[EnumC18606g.WEB_VIEW.ordinal()] = 3;
            f60375a = iArr;
        }
    }

    static {
        Date date = new Date(Long.MAX_VALUE);
        f60360p = date;
        f60361q = date;
        f60362r = new Date();
        f60363s = EnumC18606g.FACEBOOK_APPLICATION_WEB;
        CREATOR = new C18549b();
    }

    public /* synthetic */ AccessToken(String str, String str2, String str3, Collection collection, Collection collection2, Collection collection3, EnumC18606g enumC18606g, Date date, Date date2, Date date3, String str4, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, collection, collection2, collection3, enumC18606g, date, date2, date3, (i14 & 1024) != 0 ? "facebook" : str4);
    }

    @JvmStatic
    /* renamed from: d */
    public static final AccessToken m48627d() {
        return INSTANCE.m48650e();
    }

    /* renamed from: a */
    public final void m48628a(StringBuilder builder) {
        builder.append(" permissions:");
        builder.append("[");
        builder.append(TextUtils.join(", ", this.permissions));
        builder.append("]");
    }

    /* renamed from: b */
    public final EnumC18606g m48629b(EnumC18606g tokenSource, String graphDomain) {
        if (graphDomain == null || !graphDomain.equals("instagram")) {
            return tokenSource;
        }
        int i14 = C18551d.f60375a[tokenSource.ordinal()];
        return i14 != 1 ? i14 != 2 ? i14 != 3 ? tokenSource : EnumC18606g.INSTAGRAM_WEB_VIEW : EnumC18606g.INSTAGRAM_CUSTOM_CHROME_TAB : EnumC18606g.INSTAGRAM_APPLICATION_WEB;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getApplicationId() {
        return this.applicationId;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final Date getDataAccessExpirationTime() {
        return this.dataAccessExpirationTime;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AccessToken)) {
            return false;
        }
        AccessToken accessToken = (AccessToken) other;
        if (Intrinsics.m123810e(this.expires, accessToken.expires) && Intrinsics.m123810e(this.permissions, accessToken.permissions) && Intrinsics.m123810e(this.declinedPermissions, accessToken.declinedPermissions) && Intrinsics.m123810e(this.expiredPermissions, accessToken.expiredPermissions) && Intrinsics.m123810e(this.token, accessToken.token) && this.source == accessToken.source && Intrinsics.m123810e(this.lastRefresh, accessToken.lastRefresh) && Intrinsics.m123810e(this.applicationId, accessToken.applicationId) && Intrinsics.m123810e(this.userId, accessToken.userId) && Intrinsics.m123810e(this.dataAccessExpirationTime, accessToken.dataAccessExpirationTime)) {
            String str = this.graphDomain;
            if (str == null ? accessToken.graphDomain == null : Intrinsics.m123810e(str, accessToken.graphDomain)) {
                return true;
            }
        }
        return false;
    }

    @NotNull
    /* renamed from: f */
    public final Set<String> m48632f() {
        return this.declinedPermissions;
    }

    @NotNull
    /* renamed from: g */
    public final Set<String> m48633g() {
        return this.expiredPermissions;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final Date getExpires() {
        return this.expires;
    }

    public int hashCode() {
        int iHashCode = (((((((((((((((((((527 + this.expires.hashCode()) * 31) + this.permissions.hashCode()) * 31) + this.declinedPermissions.hashCode()) * 31) + this.expiredPermissions.hashCode()) * 31) + this.token.hashCode()) * 31) + this.source.hashCode()) * 31) + this.lastRefresh.hashCode()) * 31) + this.applicationId.hashCode()) * 31) + this.userId.hashCode()) * 31) + this.dataAccessExpirationTime.hashCode()) * 31;
        String str = this.graphDomain;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    /* renamed from: i, reason: from getter */
    public final String getGraphDomain() {
        return this.graphDomain;
    }

    @NotNull
    /* renamed from: j, reason: from getter */
    public final Date getLastRefresh() {
        return this.lastRefresh;
    }

    @NotNull
    /* renamed from: k */
    public final Set<String> m48637k() {
        return this.permissions;
    }

    @NotNull
    /* renamed from: n, reason: from getter */
    public final EnumC18606g getSource() {
        return this.source;
    }

    @NotNull
    /* renamed from: o, reason: from getter */
    public final String getToken() {
        return this.token;
    }

    @NotNull
    /* renamed from: p, reason: from getter */
    public final String getUserId() {
        return this.userId;
    }

    /* renamed from: q */
    public final boolean m48641q() {
        return new Date().after(this.expires);
    }

    @NotNull
    /* renamed from: r */
    public final JSONObject m48642r() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("version", 1);
        jSONObject.put("token", this.token);
        jSONObject.put("expires_at", this.expires.getTime());
        jSONObject.put("permissions", new JSONArray((Collection) this.permissions));
        jSONObject.put("declined_permissions", new JSONArray((Collection) this.declinedPermissions));
        jSONObject.put("expired_permissions", new JSONArray((Collection) this.expiredPermissions));
        jSONObject.put("last_refresh", this.lastRefresh.getTime());
        jSONObject.put("source", this.source.name());
        jSONObject.put("application_id", this.applicationId);
        jSONObject.put("user_id", this.userId);
        jSONObject.put("data_access_expiration_time", this.dataAccessExpirationTime.getTime());
        String str = this.graphDomain;
        if (str != null) {
            jSONObject.put("graph_domain", str);
        }
        return jSONObject;
    }

    /* renamed from: s */
    public final String m48643s() {
        C18749v c18749v = C18749v.f61004a;
        return C18749v.m49416H(EnumC18603e0.INCLUDE_ACCESS_TOKENS) ? this.token : "ACCESS_TOKEN_REMOVED";
    }

    @NotNull
    public String toString() {
        StringBuilder sb4 = new StringBuilder();
        sb4.append("{AccessToken");
        sb4.append(" token:");
        sb4.append(m48643s());
        m48628a(sb4);
        sb4.append("}");
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "builder.toString()");
        return string;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeLong(this.expires.getTime());
        dest.writeStringList(new ArrayList(this.permissions));
        dest.writeStringList(new ArrayList(this.declinedPermissions));
        dest.writeStringList(new ArrayList(this.expiredPermissions));
        dest.writeString(this.token);
        dest.writeString(this.source.name());
        dest.writeLong(this.lastRefresh.getTime());
        dest.writeString(this.applicationId);
        dest.writeString(this.userId);
        dest.writeLong(this.dataAccessExpirationTime.getTime());
        dest.writeString(this.graphDomain);
    }

    @JvmOverloads
    public AccessToken(@NotNull String accessToken, @NotNull String applicationId, @NotNull String userId, Collection<String> collection, Collection<String> collection2, Collection<String> collection3, EnumC18606g enumC18606g, Date date, Date date2, Date date3, String str) {
        Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        Intrinsics.checkNotNullParameter(applicationId, "applicationId");
        Intrinsics.checkNotNullParameter(userId, "userId");
        C57571l0.m179998g(accessToken, "accessToken");
        C57571l0.m179998g(applicationId, "applicationId");
        C57571l0.m179998g(userId, "userId");
        this.expires = date == null ? f60361q : date;
        Set<String> setUnmodifiableSet = Collections.unmodifiableSet(collection != null ? new HashSet(collection) : new HashSet());
        Intrinsics.checkNotNullExpressionValue(setUnmodifiableSet, "unmodifiableSet(if (permissions != null) HashSet(permissions) else HashSet())");
        this.permissions = setUnmodifiableSet;
        Set<String> setUnmodifiableSet2 = Collections.unmodifiableSet(collection2 != null ? new HashSet(collection2) : new HashSet());
        Intrinsics.checkNotNullExpressionValue(setUnmodifiableSet2, "unmodifiableSet(\n            if (declinedPermissions != null) HashSet(declinedPermissions) else HashSet())");
        this.declinedPermissions = setUnmodifiableSet2;
        Set<String> setUnmodifiableSet3 = Collections.unmodifiableSet(collection3 != null ? new HashSet(collection3) : new HashSet());
        Intrinsics.checkNotNullExpressionValue(setUnmodifiableSet3, "unmodifiableSet(\n            if (expiredPermissions != null) HashSet(expiredPermissions) else HashSet())");
        this.expiredPermissions = setUnmodifiableSet3;
        this.token = accessToken;
        this.source = m48629b(enumC18606g == null ? f60363s : enumC18606g, str);
        this.lastRefresh = date2 == null ? f60362r : date2;
        this.applicationId = applicationId;
        this.userId = userId;
        this.dataAccessExpirationTime = (date3 == null || date3.getTime() == 0) ? f60361q : date3;
        this.graphDomain = str == null ? "facebook" : str;
    }

    public AccessToken(@NotNull Parcel parcel) {
        EnumC18606g enumC18606gValueOf;
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.expires = new Date(parcel.readLong());
        ArrayList arrayList = new ArrayList();
        parcel.readStringList(arrayList);
        Set<String> setUnmodifiableSet = Collections.unmodifiableSet(new HashSet(arrayList));
        Intrinsics.checkNotNullExpressionValue(setUnmodifiableSet, "unmodifiableSet(HashSet(permissionsList))");
        this.permissions = setUnmodifiableSet;
        arrayList.clear();
        parcel.readStringList(arrayList);
        Set<String> setUnmodifiableSet2 = Collections.unmodifiableSet(new HashSet(arrayList));
        Intrinsics.checkNotNullExpressionValue(setUnmodifiableSet2, "unmodifiableSet(HashSet(permissionsList))");
        this.declinedPermissions = setUnmodifiableSet2;
        arrayList.clear();
        parcel.readStringList(arrayList);
        Set<String> setUnmodifiableSet3 = Collections.unmodifiableSet(new HashSet(arrayList));
        Intrinsics.checkNotNullExpressionValue(setUnmodifiableSet3, "unmodifiableSet(HashSet(permissionsList))");
        this.expiredPermissions = setUnmodifiableSet3;
        this.token = C57571l0.m180002k(parcel.readString(), "token");
        String string = parcel.readString();
        if (string != null) {
            enumC18606gValueOf = EnumC18606g.valueOf(string);
        } else {
            enumC18606gValueOf = f60363s;
        }
        this.source = enumC18606gValueOf;
        this.lastRefresh = new Date(parcel.readLong());
        this.applicationId = C57571l0.m180002k(parcel.readString(), "applicationId");
        this.userId = C57571l0.m180002k(parcel.readString(), "userId");
        this.dataAccessExpirationTime = new Date(parcel.readLong());
        this.graphDomain = parcel.readString();
    }
}
