package com.onetrust.otpublishers.headless.Public.DataModel;

import java.net.URL;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\n"}, m122960d2 = {"Lcom/onetrust/otpublishers/headless/Public/DataModel/OTCustomConfigurator;", "", "()V", "proxyManager", "Lcom/onetrust/otpublishers/headless/Public/DataModel/OTProxyManager;", "getProxyDomainURL", "", "proxyType", "Lcom/onetrust/otpublishers/headless/Public/DataModel/OTProxyType;", "Companion", "OTPublishersHeadlessSDK_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
/* loaded from: classes11.dex */
public final class OTCustomConfigurator {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: b */
    public static OTCustomConfigurator f65012b;

    /* renamed from: a */
    public OTProxyManager f65013a;

    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0007J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0007R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0006\u0010\u0002\u001a\u0004\b\u0007\u0010\b¨\u0006\u0011"}, m122960d2 = {"Lcom/onetrust/otpublishers/headless/Public/DataModel/OTCustomConfigurator$Companion;", "", "()V", "privateSharedInstance", "Lcom/onetrust/otpublishers/headless/Public/DataModel/OTCustomConfigurator;", "sharedInstance", "getSharedInstance$annotations", "getSharedInstance", "()Lcom/onetrust/otpublishers/headless/Public/DataModel/OTCustomConfigurator;", "getProxyDomainURLString", "", "proxyType", "Lcom/onetrust/otpublishers/headless/Public/DataModel/OTProxyType;", "setupProxyManager", "", "manager", "Lcom/onetrust/otpublishers/headless/Public/DataModel/OTProxyManager;", "OTPublishersHeadlessSDK_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @JvmStatic
        @NotNull
        public final String getProxyDomainURLString(@NotNull OTProxyType proxyType) {
            Intrinsics.checkNotNullParameter(proxyType, "proxyType");
            if (OTCustomConfigurator.f65012b == null) {
                return "";
            }
            OTCustomConfigurator oTCustomConfigurator = OTCustomConfigurator.f65012b;
            Intrinsics.m123812g(oTCustomConfigurator);
            return OTCustomConfigurator.access$getProxyDomainURL(oTCustomConfigurator, proxyType);
        }

        public final OTCustomConfigurator getSharedInstance() {
            if (OTCustomConfigurator.f65012b == null) {
                OTCustomConfigurator.f65012b = new OTCustomConfigurator(null);
            }
            return OTCustomConfigurator.f65012b;
        }

        @JvmStatic
        public final void setupProxyManager(@NotNull OTProxyManager manager) {
            Intrinsics.checkNotNullParameter(manager, "manager");
            if (OTCustomConfigurator.f65012b == null) {
                OTCustomConfigurator.f65012b = new OTCustomConfigurator(null);
            }
            OTCustomConfigurator oTCustomConfigurator = OTCustomConfigurator.f65012b;
            if (oTCustomConfigurator == null) {
                return;
            }
            oTCustomConfigurator.f65013a = manager;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public static /* synthetic */ void getSharedInstance$annotations() {
        }
    }

    private OTCustomConfigurator() {
    }

    public static final String access$getProxyDomainURL(OTCustomConfigurator oTCustomConfigurator, OTProxyType oTProxyType) {
        OTProxyManager oTProxyManager = oTCustomConfigurator.f65013a;
        URL proxyDomain = oTProxyManager != null ? oTProxyManager.getProxyDomain(oTProxyType) : null;
        if (proxyDomain == null) {
            return "";
        }
        String string = proxyDomain.toString();
        Intrinsics.checkNotNullExpressionValue(string, "proxyDomainURL.toString()");
        return string.length() == 0 ? "" : string;
    }

    @JvmStatic
    @NotNull
    public static final String getProxyDomainURLString(@NotNull OTProxyType oTProxyType) {
        return INSTANCE.getProxyDomainURLString(oTProxyType);
    }

    public static final OTCustomConfigurator getSharedInstance() {
        return INSTANCE.getSharedInstance();
    }

    @JvmStatic
    public static final void setupProxyManager(@NotNull OTProxyManager oTProxyManager) {
        INSTANCE.setupProxyManager(oTProxyManager);
    }

    public /* synthetic */ OTCustomConfigurator(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
