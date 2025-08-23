package com.facebook.login;

import android.os.Bundle;
import android.util.Base64;
import com.expedia.bookings.universallogin.UniversalLoginWebViewClientViewModel;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.facebook.C18749v;
import com.facebook.EnumC18597c0;
import com.facebook.FacebookException;
import com.facebook.GraphRequest;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.C41123b;
import kotlin.ranges.CharRange;
import kotlin.ranges.IntRange;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;

/* compiled from: PKCEUtil.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lcom/facebook/login/c0;", "", "<init>", "()V", "", "codeVerifier", "", "d", "(Ljava/lang/String;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/lang/String;", "Lcom/facebook/login/a;", "codeChallengeMethod", "b", "(Ljava/lang/String;Lcom/facebook/login/a;)Ljava/lang/String;", "authorizationCode", "redirectUri", "Lcom/facebook/GraphRequest;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/facebook/GraphRequest;", "facebook-common_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: com.facebook.login.c0 */
/* loaded from: classes9.dex */
public final class C18671c0 {

    /* renamed from: a */
    @NotNull
    public static final C18671c0 f60789a = new C18671c0();

    @JvmStatic
    @NotNull
    /* renamed from: a */
    public static final GraphRequest m49214a(@NotNull String authorizationCode, @NotNull String redirectUri, @NotNull String codeVerifier) {
        Intrinsics.checkNotNullParameter(authorizationCode, "authorizationCode");
        Intrinsics.checkNotNullParameter(redirectUri, "redirectUri");
        Intrinsics.checkNotNullParameter(codeVerifier, "codeVerifier");
        Bundle bundle = new Bundle();
        bundle.putString(UniversalLoginWebViewClientViewModel.PARAM_KEY_CODE, authorizationCode);
        bundle.putString("client_id", C18749v.m49443m());
        bundle.putString("redirect_uri", redirectUri);
        bundle.putString("code_verifier", codeVerifier);
        GraphRequest graphRequestM48786x = GraphRequest.INSTANCE.m48786x(null, "oauth/access_token", null);
        graphRequestM48786x.m48719G(EnumC18597c0.GET);
        graphRequestM48786x.m48720H(bundle);
        return graphRequestM48786x;
    }

    @JvmStatic
    @NotNull
    /* renamed from: b */
    public static final String m49215b(@NotNull String codeVerifier, @NotNull EnumC18666a codeChallengeMethod) throws FacebookException, NoSuchAlgorithmException {
        Intrinsics.checkNotNullParameter(codeVerifier, "codeVerifier");
        Intrinsics.checkNotNullParameter(codeChallengeMethod, "codeChallengeMethod");
        if (!m49217d(codeVerifier)) {
            throw new FacebookException("Invalid Code Verifier.");
        }
        if (codeChallengeMethod == EnumC18666a.PLAIN) {
            return codeVerifier;
        }
        try {
            byte[] bytes = codeVerifier.getBytes(Charsets.US_ASCII);
            Intrinsics.checkNotNullExpressionValue(bytes, "(this as java.lang.String).getBytes(charset)");
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            messageDigest.update(bytes, 0, bytes.length);
            String strEncodeToString = Base64.encodeToString(messageDigest.digest(), 11);
            Intrinsics.checkNotNullExpressionValue(strEncodeToString, "{\n      // try to generate challenge with S256\n      val bytes: ByteArray = codeVerifier.toByteArray(Charsets.US_ASCII)\n      val messageDigest = MessageDigest.getInstance(\"SHA-256\")\n      messageDigest.update(bytes, 0, bytes.size)\n      val digest = messageDigest.digest()\n\n      Base64.encodeToString(digest, Base64.URL_SAFE or Base64.NO_PADDING or Base64.NO_WRAP)\n    }");
            return strEncodeToString;
        } catch (Exception e14) {
            throw new FacebookException(e14);
        }
    }

    @JvmStatic
    @NotNull
    /* renamed from: c */
    public static final String m49216c() {
        int iM123988z = C41123b.m123988z(new IntRange(43, 128), Random.INSTANCE);
        List listW0 = CollectionsKt.m123320W0(CollectionsKt.m123320W0(CollectionsKt.m123320W0(CollectionsKt.m123320W0(CollectionsKt.m123319V0(CollectionsKt.m123317T0(new CharRange('a', 'z'), new CharRange('A', 'Z')), new CharRange('0', '9')), '-'), '.'), '_'), '~');
        ArrayList arrayList = new ArrayList(iM123988z);
        for (int i14 = 0; i14 < iM123988z; i14++) {
            Character ch4 = (Character) CollectionsKt.m123321X0(listW0, Random.INSTANCE);
            ch4.charValue();
            arrayList.add(ch4);
        }
        return CollectionsKt.m123302E0(arrayList, "", null, null, 0, null, null, 62, null);
    }

    @JvmStatic
    /* renamed from: d */
    public static final boolean m49217d(String codeVerifier) {
        if (codeVerifier == null || codeVerifier.length() == 0 || codeVerifier.length() < 43 || codeVerifier.length() > 128) {
            return false;
        }
        return new Regex("^[-._~A-Za-z0-9]+$").m130253h(codeVerifier);
    }
}
