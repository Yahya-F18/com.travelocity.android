package com.p063eg.clickstream;

import com.expediagroup.p150ui.platform.mojo.protocol.model.ClickstreamPayload;
import com.google.gson.AbstractC19433k;
import com.google.gson.C19427e;
import com.google.gson.C19435m;
import com.p063eg.clickstream.api.SdkContextProvider;
import com.p063eg.clickstream.event_merger.EventMerger;
import com.p063eg.clickstream.schema_v4.Event;
import com.p063eg.clickstream.schema_v4.android_application.AndroidApplication;
import com.p063eg.clickstream.schema_v4.android_application.PageProductLine;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vx3.C78546a;

/* compiled from: ClickstreamPayloadFactory2.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B3\b\u0001\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ/\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0000¢\u0006\u0004\b\u0015\u0010\u0016J/\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00182\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0000¢\u0006\u0004\b\u0015\u0010\u001aJ#\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u001b2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0000¢\u0006\u0004\b\u0015\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001dR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001eR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001fR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010 R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010!¨\u0006\""}, m122960d2 = {"Lcom/eg/clickstream/ClickstreamPayloadFactory2;", "", "Lcom/google/gson/e;", "gson", "Lcom/eg/clickstream/JsonMerger;", "merger", "Lcom/eg/clickstream/ApplicationDataProvider;", "applicationDataProvider", "Lcom/eg/clickstream/api/SdkContextProvider;", "sdkContextProvider", "Lcom/eg/clickstream/event_merger/EventMerger;", "eventMerger", "<init>", "(Lcom/google/gson/e;Lcom/eg/clickstream/JsonMerger;Lcom/eg/clickstream/ApplicationDataProvider;Lcom/eg/clickstream/api/SdkContextProvider;Lcom/eg/clickstream/event_merger/EventMerger;)V", "Lcom/eg/clickstream/schema_v4/Event;", "event", "Lcom/eg/clickstream/schema_v4/android_application/PageProductLine;", "pageProductLine", "", ClickstreamPayload.JSON_PROPERTY_SERVER_PAYLOAD, "Lcom/google/gson/k;", "newPayload$clickstream_sdk_android_release", "(Lcom/eg/clickstream/schema_v4/Event;Lcom/eg/clickstream/schema_v4/android_application/PageProductLine;Ljava/lang/String;)Lcom/google/gson/k;", "newPayload", "Lcom/eg/clickstream/schema_v5/Event;", "Lcom/eg/clickstream/schema_v5/android_application/PageProductLine;", "(Lcom/eg/clickstream/schema_v5/Event;Lcom/eg/clickstream/schema_v5/android_application/PageProductLine;Ljava/lang/String;)Lcom/google/gson/k;", "Lcom/eg/clickstream/partner_central_clickstream/schema_v1/Event;", "(Lcom/eg/clickstream/partner_central_clickstream/schema_v1/Event;Ljava/lang/String;)Lcom/google/gson/k;", "Lcom/google/gson/e;", "Lcom/eg/clickstream/JsonMerger;", "Lcom/eg/clickstream/ApplicationDataProvider;", "Lcom/eg/clickstream/api/SdkContextProvider;", "Lcom/eg/clickstream/event_merger/EventMerger;", "clickstream-sdk-android_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* loaded from: classes12.dex */
public final class ClickstreamPayloadFactory2 {

    @NotNull
    private final ApplicationDataProvider applicationDataProvider;

    @NotNull
    private final EventMerger eventMerger;

    @NotNull
    private final C19427e gson;

    @NotNull
    private final JsonMerger merger;

    @NotNull
    private final SdkContextProvider sdkContextProvider;

    public ClickstreamPayloadFactory2(@NotNull C19427e gson, @NotNull JsonMerger merger, @NotNull ApplicationDataProvider applicationDataProvider, @NotNull SdkContextProvider sdkContextProvider, @NotNull EventMerger eventMerger) {
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(merger, "merger");
        Intrinsics.checkNotNullParameter(applicationDataProvider, "applicationDataProvider");
        Intrinsics.checkNotNullParameter(sdkContextProvider, "sdkContextProvider");
        Intrinsics.checkNotNullParameter(eventMerger, "eventMerger");
        this.gson = gson;
        this.merger = merger;
        this.applicationDataProvider = applicationDataProvider;
        this.sdkContextProvider = sdkContextProvider;
        this.eventMerger = eventMerger;
    }

    public static /* synthetic */ AbstractC19433k newPayload$clickstream_sdk_android_release$default(ClickstreamPayloadFactory2 clickstreamPayloadFactory2, Event event, PageProductLine pageProductLine, String str, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            pageProductLine = null;
        }
        if ((i14 & 4) != 0) {
            str = null;
        }
        return clickstreamPayloadFactory2.newPayload$clickstream_sdk_android_release(event, pageProductLine, str);
    }

    @NotNull
    public final AbstractC19433k newPayload$clickstream_sdk_android_release(@NotNull Event event, PageProductLine pageProductLine, String serverPayload) {
        Object objM122974b;
        ApplicationDataProvider applicationDataProvider;
        Intrinsics.checkNotNullParameter(event, "event");
        try {
            Result.Companion companion = Result.INSTANCE;
            applicationDataProvider = this.applicationDataProvider;
        } catch (Throwable th4) {
            Result.Companion companion2 = Result.INSTANCE;
            objM122974b = Result.m122974b(ResultKt.m122983a(th4));
        }
        if (!(applicationDataProvider instanceof ClickstreamApplicationDataProvider)) {
            throw new IllegalStateException("Missing implementation of ClickstreamApplicationDataProvider");
        }
        AndroidApplication applicationDataV4 = ((ClickstreamApplicationDataProvider) applicationDataProvider).getApplicationDataV4();
        if (applicationDataV4.getExperience().getPageProductLine() == null) {
            applicationDataV4.getExperience().setPageProductLine(pageProductLine);
        }
        C19435m c19435mM53956k = this.gson.m53897D(event).m53956k();
        EventMerger eventMerger = this.eventMerger;
        Intrinsics.m123812g(c19435mM53956k);
        C19435m c19435mMerge = eventMerger.merge(c19435mM53956k, serverPayload);
        AbstractC19433k abstractC19433kM53897D = this.gson.m53897D(applicationDataV4);
        Intrinsics.m123813h(abstractC19433kM53897D, "null cannot be cast to non-null type com.google.gson.JsonObject");
        AbstractC19433k abstractC19433kM53897D2 = this.gson.m53897D(this.sdkContextProvider.getAndroidSdkDataV4());
        Intrinsics.m123813h(abstractC19433kM53897D2, "null cannot be cast to non-null type com.google.gson.JsonObject");
        AbstractC19433k abstractC19433kDeepMerge = this.merger.deepMerge(c19435mMerge, (C19435m) abstractC19433kM53897D);
        Intrinsics.m123813h(abstractC19433kDeepMerge, "null cannot be cast to non-null type com.google.gson.JsonObject");
        JsonMerger jsonMerger = this.merger;
        objM122974b = Result.m122974b(jsonMerger.deepMerge((C19435m) abstractC19433kDeepMerge, (C19435m) abstractC19433kM53897D2));
        Throwable thM122977e = Result.m122977e(objM122974b);
        if (thM122977e != null) {
            C78546a.m246635e(thM122977e, "Failed to create Clickstream payload", new Object[0]);
            objM122974b = new C19435m();
        }
        return (AbstractC19433k) objM122974b;
    }

    public static /* synthetic */ AbstractC19433k newPayload$clickstream_sdk_android_release$default(ClickstreamPayloadFactory2 clickstreamPayloadFactory2, com.p063eg.clickstream.schema_v5.Event event, com.p063eg.clickstream.schema_v5.android_application.PageProductLine pageProductLine, String str, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            pageProductLine = null;
        }
        if ((i14 & 4) != 0) {
            str = null;
        }
        return clickstreamPayloadFactory2.newPayload$clickstream_sdk_android_release(event, pageProductLine, str);
    }

    public static /* synthetic */ AbstractC19433k newPayload$clickstream_sdk_android_release$default(ClickstreamPayloadFactory2 clickstreamPayloadFactory2, com.p063eg.clickstream.partner_central_clickstream.schema_v1.Event event, String str, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            str = null;
        }
        return clickstreamPayloadFactory2.newPayload$clickstream_sdk_android_release(event, str);
    }

    @NotNull
    public final AbstractC19433k newPayload$clickstream_sdk_android_release(@NotNull com.p063eg.clickstream.schema_v5.Event event, com.p063eg.clickstream.schema_v5.android_application.PageProductLine pageProductLine, String serverPayload) {
        Object objM122974b;
        ApplicationDataProvider applicationDataProvider;
        Intrinsics.checkNotNullParameter(event, "event");
        try {
            Result.Companion companion = Result.INSTANCE;
            applicationDataProvider = this.applicationDataProvider;
        } catch (Throwable th4) {
            Result.Companion companion2 = Result.INSTANCE;
            objM122974b = Result.m122974b(ResultKt.m122983a(th4));
        }
        if (applicationDataProvider instanceof ClickstreamApplicationDataProvider) {
            com.p063eg.clickstream.schema_v5.android_application.AndroidApplication applicationDataV5 = ((ClickstreamApplicationDataProvider) applicationDataProvider).getApplicationDataV5();
            if (applicationDataV5.getExperience().getPageProductLine() == null) {
                applicationDataV5.getExperience().setPageProductLine(pageProductLine);
            }
            C19435m c19435mM53956k = this.gson.m53897D(event).m53956k();
            EventMerger eventMerger = this.eventMerger;
            Intrinsics.m123812g(c19435mM53956k);
            C19435m c19435mMerge = eventMerger.merge(c19435mM53956k, serverPayload);
            AbstractC19433k abstractC19433kM53897D = this.gson.m53897D(applicationDataV5);
            Intrinsics.m123813h(abstractC19433kM53897D, "null cannot be cast to non-null type com.google.gson.JsonObject");
            AbstractC19433k abstractC19433kM53897D2 = this.gson.m53897D(this.sdkContextProvider.getAndroidSdkDataV5());
            Intrinsics.m123813h(abstractC19433kM53897D2, "null cannot be cast to non-null type com.google.gson.JsonObject");
            AbstractC19433k abstractC19433kDeepMerge = this.merger.deepMerge(c19435mMerge, (C19435m) abstractC19433kM53897D);
            Intrinsics.m123813h(abstractC19433kDeepMerge, "null cannot be cast to non-null type com.google.gson.JsonObject");
            JsonMerger jsonMerger = this.merger;
            objM122974b = Result.m122974b(jsonMerger.deepMerge((C19435m) abstractC19433kDeepMerge, (C19435m) abstractC19433kM53897D2));
            Throwable thM122977e = Result.m122977e(objM122974b);
            if (thM122977e != null) {
                C78546a.m246635e(thM122977e, "Failed to create Clickstream payload", new Object[0]);
                objM122974b = new C19435m();
            }
            return (AbstractC19433k) objM122974b;
        }
        throw new IllegalStateException("Missing implementation of ClickstreamApplicationDataProvider");
    }

    @NotNull
    public final AbstractC19433k newPayload$clickstream_sdk_android_release(@NotNull com.p063eg.clickstream.partner_central_clickstream.schema_v1.Event event, String serverPayload) {
        Object objM122974b;
        ApplicationDataProvider applicationDataProvider;
        Intrinsics.checkNotNullParameter(event, "event");
        try {
            Result.Companion companion = Result.INSTANCE;
            applicationDataProvider = this.applicationDataProvider;
        } catch (Throwable th4) {
            Result.Companion companion2 = Result.INSTANCE;
            objM122974b = Result.m122974b(ResultKt.m122983a(th4));
        }
        if (applicationDataProvider instanceof PartnerTenantApplicationDataProvider) {
            com.p063eg.clickstream.partner_central_clickstream.schema_v1.android_application.AndroidApplication applicationDataPartnerTenantV1 = ((PartnerTenantApplicationDataProvider) applicationDataProvider).getApplicationDataPartnerTenantV1();
            C19435m c19435mM53956k = this.gson.m53897D(event).m53956k();
            EventMerger eventMerger = this.eventMerger;
            Intrinsics.m123812g(c19435mM53956k);
            C19435m c19435mMerge = eventMerger.merge(c19435mM53956k, serverPayload);
            AbstractC19433k abstractC19433kM53897D = this.gson.m53897D(applicationDataPartnerTenantV1);
            Intrinsics.m123813h(abstractC19433kM53897D, "null cannot be cast to non-null type com.google.gson.JsonObject");
            AbstractC19433k abstractC19433kM53897D2 = this.gson.m53897D(this.sdkContextProvider.getAndroidSdkDataPartnerTenantV1());
            Intrinsics.m123813h(abstractC19433kM53897D2, "null cannot be cast to non-null type com.google.gson.JsonObject");
            AbstractC19433k abstractC19433kDeepMerge = this.merger.deepMerge(c19435mMerge, (C19435m) abstractC19433kM53897D);
            Intrinsics.m123813h(abstractC19433kDeepMerge, "null cannot be cast to non-null type com.google.gson.JsonObject");
            JsonMerger jsonMerger = this.merger;
            objM122974b = Result.m122974b(jsonMerger.deepMerge((C19435m) abstractC19433kDeepMerge, (C19435m) abstractC19433kM53897D2));
            Throwable thM122977e = Result.m122977e(objM122974b);
            if (thM122977e != null) {
                C78546a.m246635e(thM122977e, "Failed to create Clickstream payload", new Object[0]);
                objM122974b = new C19435m();
            }
            return (AbstractC19433k) objM122974b;
        }
        throw new IllegalStateException("For tenant events, your ApplicationDataProvider must implement PartnerTenantApplicationDataProvider.");
    }
}
