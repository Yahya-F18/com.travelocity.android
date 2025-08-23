package t03;

import com.expedia.analytics.legacy.carnival.model.CarnivalConstants;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import x03.EnumC81284e;
import x03.EnumC81319l;

/* compiled from: ULClientInfoConfig.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\u0004R\u0014\u0010\r\u001a\u00020\n8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0011\u001a\u00020\u000e8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0014\u001a\u0004\u0018\u00010\n8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0016\u001a\u0004\u0018\u00010\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0004R\u0016\u0010\u0018\u001a\u0004\u0018\u00010\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0004R\u0014\u0010\u001c\u001a\u00020\u00198&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001e\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0004R\u0014\u0010 \u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u0004R\u0014\u0010$\u001a\u00020!8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#R\u0014\u0010&\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b%\u0010\u0004¨\u0006'"}, m122960d2 = {"Lt03/i;", "", "", "getApplicationName", "()Ljava/lang/String;", "applicationName", "getApplicationVersion", "applicationVersion", "getDuaid", CarnivalConstants.APP_OPEN_LAUNCH_RELAUNCH_DUAID, "", "getSiteId", "()I", "siteId", "Lx03/e;", "getAuthenticationState", "()Lx03/e;", "authenticationState", "getEapId", "()Ljava/lang/Integer;", "eapId", "getExpUserId", "expUserId", "getTuid", "tuid", "Lx03/l;", "getDeviceType", "()Lx03/l;", "deviceType", "getLocale", C20314k.a.f69542n, "getCurrency", "currency", "Lt03/b;", "getExposureInputsProvider", "()Lt03/b;", "exposureInputsProvider", "getBaseEndpointURL", "baseEndpointURL", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: t03.i */
/* loaded from: classes3.dex */
public interface InterfaceC71307i {
    @NotNull
    String getApplicationName();

    @NotNull
    String getApplicationVersion();

    @NotNull
    EnumC81284e getAuthenticationState();

    @NotNull
    String getBaseEndpointURL();

    @NotNull
    String getCurrency();

    @NotNull
    EnumC81319l getDeviceType();

    @NotNull
    String getDuaid();

    Integer getEapId();

    String getExpUserId();

    @NotNull
    InterfaceC71300b getExposureInputsProvider();

    @NotNull
    String getLocale();

    int getSiteId();

    String getTuid();
}
