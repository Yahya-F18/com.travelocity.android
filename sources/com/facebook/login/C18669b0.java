package com.facebook.login;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: NonceUtil.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/facebook/login/b0;", "", "<init>", "()V", "", "nonce", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Z", "facebook-common_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: com.facebook.login.b0 */
/* loaded from: classes9.dex */
public final class C18669b0 {

    /* renamed from: a */
    @NotNull
    public static final C18669b0 f60784a = new C18669b0();

    @JvmStatic
    /* renamed from: a */
    public static final boolean m49204a(String nonce) {
        if (nonce == null || nonce.length() == 0) {
            return false;
        }
        return !(StringsKt.m130333k0(nonce, ' ', 0, false, 6, null) >= 0);
    }
}
