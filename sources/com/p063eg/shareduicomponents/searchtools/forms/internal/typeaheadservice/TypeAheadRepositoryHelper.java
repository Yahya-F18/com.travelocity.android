package com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice;

import com.expedia.bookings.utils.Constants;
import io.ably.lib.util.AgentHeaderCreator;
import kotlin.Metadata;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: TypeAheadRepositoryHelper.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\r\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\n\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0005J\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u000f\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005J\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005J\b\u0010\u0012\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u0013\u001a\u00020\f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0005J\b\u0010\u0015\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u0016\u001a\u00020\f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0005J\b\u0010\u0017\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u0018\u001a\u00020\f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0005R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0019"}, m122960d2 = {"Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/TypeAheadRepositoryHelper;", "", "<init>", "()V", "appName", "", Constants.APP_VERSION_COOKIE, "bexClient", "hcomClient", "vrboClient", "getAppName", "setAppName", "", "name", "getAppVersion", "setAppVersion", "version", "getAppAgent", "getBexClient", "setBexClient", "client", "getHcomClient", "setHcomClient", "getVrboClient", "setVrboClient", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes2.dex */
public final class TypeAheadRepositoryHelper {
    private static String appName;
    private static String appVersion;
    private static String bexClient;
    private static String hcomClient;
    private static String vrboClient;

    @NotNull
    public static final TypeAheadRepositoryHelper INSTANCE = new TypeAheadRepositoryHelper();
    public static final int $stable = 8;

    private TypeAheadRepositoryHelper() {
    }

    public final String getAppAgent() {
        String str;
        String str2 = appName;
        if (str2 == null || StringsKt.m130339n0(str2) || (str = appVersion) == null || StringsKt.m130339n0(str)) {
            return "";
        }
        return appName + AgentHeaderCreator.AGENT_DIVIDER + appVersion + " ";
    }

    public final String getAppName() {
        return appName;
    }

    public final String getAppVersion() {
        return appVersion;
    }

    public final String getBexClient() {
        return bexClient;
    }

    public final String getHcomClient() {
        return hcomClient;
    }

    public final String getVrboClient() {
        return vrboClient;
    }

    public final void setAppName(String name) {
        appName = name;
    }

    public final void setAppVersion(String version) {
        appVersion = version;
    }

    public final void setBexClient(String client) {
        bexClient = client;
    }

    public final void setHcomClient(String client) {
        hcomClient = client;
    }

    public final void setVrboClient(String client) {
        vrboClient = client;
    }
}
