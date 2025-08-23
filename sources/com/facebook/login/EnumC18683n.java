package com.facebook.login;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import java.util.Arrays;
import kotlin.Metadata;

/* compiled from: LoginBehavior.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000b\n\u0002\b\u001b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001BA\b\u0012\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u0002¢\u0006\u0004\b\u000e\u0010\rJ\r\u0010\u000f\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\rJ\r\u0010\u0010\u001a\u00020\u0002¢\u0006\u0004\b\u0010\u0010\rJ\r\u0010\u0011\u001a\u00020\u0002¢\u0006\u0004\b\u0011\u0010\rJ\r\u0010\u0012\u001a\u00020\u0002¢\u0006\u0004\b\u0012\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0014R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0014R\u0014\u0010\u0007\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0014R\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0014R\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0014j\u0002\b\u001aj\u0002\b\fj\u0002\b\u0012j\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u001d"}, m122960d2 = {"Lcom/facebook/login/n;", "", "", "allowsGetTokenAuth", "allowsKatanaAuth", "allowsWebViewAuth", "allowsDeviceAuth", "allowsCustomTabAuth", "allowsFacebookLiteAuth", "allowsInstagramAppAuth", "<init>", "(Ljava/lang/String;IZZZZZZZ)V", "l", "()Z", "p", "q", "i", "b", "m", "d", "Z", "e", PhoneLaunchActivity.TAG, "g", "h", "j", "k", "n", "o", "facebook-common_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: com.facebook.login.n */
/* loaded from: classes9.dex */
public enum EnumC18683n {
    NATIVE_WITH_FALLBACK(true, true, true, false, true, true, true),
    NATIVE_ONLY(true, true, false, false, false, true, true),
    KATANA_ONLY(false, true, false, false, false, false, false),
    WEB_ONLY(false, false, true, false, true, false, false),
    WEB_VIEW_ONLY(false, false, true, false, false, false, false),
    DIALOG_ONLY(false, true, true, false, true, true, true),
    DEVICE_AUTH(false, false, false, true, false, false, false);


    /* renamed from: d, reason: from kotlin metadata */
    public final boolean allowsGetTokenAuth;

    /* renamed from: e, reason: from kotlin metadata */
    public final boolean allowsKatanaAuth;

    /* renamed from: f, reason: from kotlin metadata */
    public final boolean allowsWebViewAuth;

    /* renamed from: g, reason: from kotlin metadata */
    public final boolean allowsDeviceAuth;

    /* renamed from: h, reason: from kotlin metadata */
    public final boolean allowsCustomTabAuth;

    /* renamed from: i, reason: from kotlin metadata */
    public final boolean allowsFacebookLiteAuth;

    /* renamed from: j, reason: from kotlin metadata */
    public final boolean allowsInstagramAppAuth;

    EnumC18683n(boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, boolean z24) {
        this.allowsGetTokenAuth = z14;
        this.allowsKatanaAuth = z15;
        this.allowsWebViewAuth = z16;
        this.allowsDeviceAuth = z17;
        this.allowsCustomTabAuth = z18;
        this.allowsFacebookLiteAuth = z19;
        this.allowsInstagramAppAuth = z24;
    }

    /* renamed from: values, reason: to resolve conflict with enum method */
    public static EnumC18683n[] valuesCustom() {
        EnumC18683n[] enumC18683nArrValuesCustom = values();
        return (EnumC18683n[]) Arrays.copyOf(enumC18683nArrValuesCustom, enumC18683nArrValuesCustom.length);
    }

    /* renamed from: b, reason: from getter */
    public final boolean getAllowsCustomTabAuth() {
        return this.allowsCustomTabAuth;
    }

    /* renamed from: i, reason: from getter */
    public final boolean getAllowsDeviceAuth() {
        return this.allowsDeviceAuth;
    }

    /* renamed from: l, reason: from getter */
    public final boolean getAllowsGetTokenAuth() {
        return this.allowsGetTokenAuth;
    }

    /* renamed from: m, reason: from getter */
    public final boolean getAllowsInstagramAppAuth() {
        return this.allowsInstagramAppAuth;
    }

    /* renamed from: p, reason: from getter */
    public final boolean getAllowsKatanaAuth() {
        return this.allowsKatanaAuth;
    }

    /* renamed from: q, reason: from getter */
    public final boolean getAllowsWebViewAuth() {
        return this.allowsWebViewAuth;
    }
}
