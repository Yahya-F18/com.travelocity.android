package com.expedia.bookings.androidcommon.cookiemanagement;

import com.expedia.bookings.androidcommon.cookiemanagement.util.PlatformDeviceCookieUtil;
import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.Cookie;
import org.jetbrains.annotations.NotNull;

/* compiled from: CookieMismatchCheckerImpl.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ?\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2!\u0010\u0012\u001a\u001d\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u00170\u0013H\u0016J$\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u00102\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00170\u0013H\u0002J$\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u00102\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00170\u0013H\u0002J$\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u00102\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00170\u0013H\u0002J$\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\u00102\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00170\u0013H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\u00020\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006 "}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/cookiemanagement/CookieMismatchCheckerImpl;", "Lcom/expedia/bookings/androidcommon/cookiemanagement/CookieMismatchChecker;", "deviceUserAgentIdProvider", "Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;", "cookieFactory", "Lcom/expedia/bookings/androidcommon/cookiemanagement/CookieFactory;", "cookieManagementRefactorFeatureController", "Lcom/expedia/bookings/androidcommon/cookiemanagement/CookieManagementRefactorFeatureController;", "<init>", "(Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;Lcom/expedia/bookings/androidcommon/cookiemanagement/CookieFactory;Lcom/expedia/bookings/androidcommon/cookiemanagement/CookieManagementRefactorFeatureController;)V", "mc1CookieValue", "", "getMc1CookieValue", "()Ljava/lang/String;", "performCookieMismatchChecks", "", "Lokhttp3/Cookie;", "cookies", "saveCookie", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "updatedCookie", "", "checkAndSaveDUAIDCookie", "duaidCookie", "checkAndSaveMC1Cookie", "mc1Cookie", "checkAndSaveHAVCookie", "havCookie", "checkAndSaveGUIDCookie", "guidCookie", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class CookieMismatchCheckerImpl implements CookieMismatchChecker {
    public static final int $stable = 8;

    @NotNull
    private final CookieFactory cookieFactory;

    @NotNull
    private final CookieManagementRefactorFeatureController cookieManagementRefactorFeatureController;

    @NotNull
    private final DeviceUserAgentIdProvider deviceUserAgentIdProvider;

    public CookieMismatchCheckerImpl(@NotNull DeviceUserAgentIdProvider deviceUserAgentIdProvider, @NotNull CookieFactory cookieFactory, @NotNull CookieManagementRefactorFeatureController cookieManagementRefactorFeatureController) {
        Intrinsics.checkNotNullParameter(deviceUserAgentIdProvider, "deviceUserAgentIdProvider");
        Intrinsics.checkNotNullParameter(cookieFactory, "cookieFactory");
        Intrinsics.checkNotNullParameter(cookieManagementRefactorFeatureController, "cookieManagementRefactorFeatureController");
        this.deviceUserAgentIdProvider = deviceUserAgentIdProvider;
        this.cookieFactory = cookieFactory;
        this.cookieManagementRefactorFeatureController = cookieManagementRefactorFeatureController;
    }

    private final Cookie checkAndSaveDUAIDCookie(Cookie duaidCookie, Function1<? super Cookie, Unit> saveCookie) {
        Cookie cookieCreateCookie;
        if (Intrinsics.m123810e(duaidCookie.value(), this.deviceUserAgentIdProvider.getDuaid()) || (cookieCreateCookie = this.cookieFactory.createCookie(duaidCookie.name(), this.deviceUserAgentIdProvider.getDuaid(), duaidCookie.domain(), duaidCookie.expiresAt())) == null) {
            return duaidCookie;
        }
        saveCookie.invoke(cookieCreateCookie);
        return cookieCreateCookie;
    }

    private final Cookie checkAndSaveGUIDCookie(Cookie guidCookie, Function1<? super Cookie, Unit> saveCookie) {
        Cookie cookieCreateCookie;
        if (Intrinsics.m123810e(guidCookie.value(), this.deviceUserAgentIdProvider.getDuaid()) || (cookieCreateCookie = this.cookieFactory.createCookie(guidCookie.name(), this.deviceUserAgentIdProvider.getDuaid(), guidCookie.domain(), guidCookie.expiresAt())) == null) {
            return guidCookie;
        }
        saveCookie.invoke(cookieCreateCookie);
        return cookieCreateCookie;
    }

    private final Cookie checkAndSaveHAVCookie(Cookie havCookie, Function1<? super Cookie, Unit> saveCookie) {
        Cookie cookieCreateCookie;
        if (Intrinsics.m123810e(havCookie.value(), this.deviceUserAgentIdProvider.getDuaid()) || (cookieCreateCookie = this.cookieFactory.createCookie(havCookie.name(), this.deviceUserAgentIdProvider.getDuaid(), havCookie.domain(), havCookie.expiresAt())) == null) {
            return havCookie;
        }
        saveCookie.invoke(cookieCreateCookie);
        return cookieCreateCookie;
    }

    private final Cookie checkAndSaveMC1Cookie(Cookie mc1Cookie, Function1<? super Cookie, Unit> saveCookie) {
        Cookie cookieCreateCookie;
        if (Intrinsics.m123810e(mc1Cookie.value(), getMc1CookieValue()) || (cookieCreateCookie = this.cookieFactory.createCookie(mc1Cookie.name(), getMc1CookieValue(), mc1Cookie.domain(), mc1Cookie.expiresAt())) == null) {
            return mc1Cookie;
        }
        saveCookie.invoke(cookieCreateCookie);
        return cookieCreateCookie;
    }

    private final String getMc1CookieValue() {
        StringBuilder sb4 = new StringBuilder();
        String upperCase = "guid".toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        sb4.append(upperCase);
        sb4.append("=");
        sb4.append(this.deviceUserAgentIdProvider.getGuid());
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    @Override // com.expedia.bookings.androidcommon.cookiemanagement.CookieMismatchChecker
    @NotNull
    public List<Cookie> performCookieMismatchChecks(@NotNull List<Cookie> cookies, @NotNull Function1<? super Cookie, Unit> saveCookie) {
        Intrinsics.checkNotNullParameter(cookies, "cookies");
        Intrinsics.checkNotNullParameter(saveCookie, "saveCookie");
        if (!this.cookieManagementRefactorFeatureController.isCookieMismatchCheckEnabled()) {
            return cookies;
        }
        List<Cookie> list = cookies;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        for (Cookie cookieCheckAndSaveMC1Cookie : list) {
            String strName = cookieCheckAndSaveMC1Cookie.name();
            switch (strName.hashCode()) {
                case 76123:
                    if (strName.equals(PlatformDeviceCookieUtil.MC1)) {
                        cookieCheckAndSaveMC1Cookie = checkAndSaveMC1Cookie(cookieCheckAndSaveMC1Cookie, saveCookie);
                        break;
                    } else {
                        break;
                    }
                case 103069:
                    if (strName.equals(PlatformDeviceCookieUtil.HAV)) {
                        cookieCheckAndSaveMC1Cookie = checkAndSaveHAVCookie(cookieCheckAndSaveMC1Cookie, saveCookie);
                        break;
                    } else {
                        break;
                    }
                case 3184265:
                    if (strName.equals("guid")) {
                        cookieCheckAndSaveMC1Cookie = checkAndSaveGUIDCookie(cookieCheckAndSaveMC1Cookie, saveCookie);
                        break;
                    } else {
                        break;
                    }
                case 65396459:
                    if (strName.equals(PlatformDeviceCookieUtil.DUAID)) {
                        cookieCheckAndSaveMC1Cookie = checkAndSaveDUAIDCookie(cookieCheckAndSaveMC1Cookie, saveCookie);
                        break;
                    } else {
                        break;
                    }
            }
            arrayList.add(cookieCheckAndSaveMC1Cookie);
        }
        return arrayList;
    }
}
