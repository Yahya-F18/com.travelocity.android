package com.expedia.risk.trustwidget.service;

import android.content.Context;
import android.util.Base64;
import android.util.Log;
import com.expedia.risk.trustwidget.fetcher.DeviceInfoFetcher;
import com.expedia.risk.trustwidget.fetcher.IovationFetcher;
import com.expedia.risk.trustwidget.model.client.ClientCallback;
import com.expedia.risk.trustwidget.model.client.ClientConfig;
import com.expedia.risk.trustwidget.model.deviceinfo.DeviceInfo;
import com.expedia.risk.trustwidget.model.payload.Dependency;
import com.expedia.risk.trustwidget.model.payload.Diagnostics;
import com.expedia.risk.trustwidget.model.payload.ExecutionContext;
import com.expedia.risk.trustwidget.model.payload.Status;
import com.expedia.risk.trustwidget.model.payload.TrustPayload;
import com.expedia.risk.trustwidget.store.PayloadStore;
import com.google.gson.C19427e;
import com.google.gson.C19428f;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import p397l3.C42822e;

/* loaded from: classes6.dex */
public class TrustWidgetService {
    static final String EMPTY_IOVATION_ERROR_MSG = "Empty iovation blackbox";
    static final String IOVATION_DEPENDENCY = "iovationname";
    private final DeviceInfoFetcher deviceInfoFetcher;
    private final ExecutorService executorService;
    private final C19427e gson = new C19428f().m53941i().m53935c();
    private final IovationFetcher iovationFetcher;
    private final PayloadStore payloadStore;

    public TrustWidgetService(PayloadStore payloadStore, IovationFetcher iovationFetcher, DeviceInfoFetcher deviceInfoFetcher, ExecutorService executorService) {
        this.payloadStore = payloadStore;
        this.iovationFetcher = iovationFetcher;
        this.deviceInfoFetcher = deviceInfoFetcher;
        this.executorService = executorService;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String collectAndSavePayload(Context context, boolean z14) {
        String strSerializeAndEncodeData = serializeAndEncodeData(buildTrustPayload(context, z14));
        this.payloadStore.storePayload(strSerializeAndEncodeData);
        return strSerializeAndEncodeData;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public C42822e<C42822e<DeviceInfo, ExecutionContext>, Diagnostics> getDeviceData(Context context) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        DeviceInfo deviceInfo = new DeviceInfo();
        ExecutionContext executionContext = new ExecutionContext();
        Diagnostics diagnostics = new Diagnostics();
        try {
            deviceInfo = this.deviceInfoFetcher.collectDeviceInfo(context);
            executionContext = this.deviceInfoFetcher.collectExecContext(context);
        } catch (Exception e14) {
            diagnostics.getErrors().add(e14.getMessage());
        }
        diagnostics.setTimeToProducePayload(System.currentTimeMillis() - jCurrentTimeMillis);
        return C42822e.m135050a(C42822e.m135050a(deviceInfo, executionContext), diagnostics);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public C42822e<Dependency, Diagnostics> getIovationData(Context context) {
        String data;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Diagnostics diagnostics = new Diagnostics(IOVATION_DEPENDENCY);
        try {
            data = this.iovationFetcher.getData(context);
            diagnostics.setTimeToProducePayload(System.currentTimeMillis() - jCurrentTimeMillis);
        } catch (Exception e14) {
            diagnostics.getErrors().add(e14.getMessage());
        }
        if (data != null && !data.isEmpty()) {
            return C42822e.m135050a(new Dependency(IOVATION_DEPENDENCY, data, Status.COMPLETE), diagnostics);
        }
        diagnostics.getErrors().add(EMPTY_IOVATION_ERROR_MSG);
        diagnostics.setTimeToProducePayload(System.currentTimeMillis() - jCurrentTimeMillis);
        return C42822e.m135050a(new Dependency(IOVATION_DEPENDENCY, "", Status.REQUESTED), diagnostics);
    }

    private String serializeAndEncodeData(TrustPayload trustPayload) {
        String strM53917x = this.gson.m53917x(trustPayload);
        Log.i("Json payload", strM53917x);
        return Base64.encodeToString(strM53917x.getBytes(StandardCharsets.UTF_8), 2);
    }

    public TrustPayload buildTrustPayload(final Context context, boolean z14) {
        C42822e<Dependency, Diagnostics> iovationData;
        C42822e<C42822e<DeviceInfo, ExecutionContext>, Diagnostics> deviceData;
        if (z14) {
            Future futureSubmit = this.executorService.submit(new Callable() { // from class: com.expedia.risk.trustwidget.service.b
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return this.f54920d.getIovationData(context);
                }
            });
            Future futureSubmit2 = this.executorService.submit(new Callable() { // from class: com.expedia.risk.trustwidget.service.c
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return this.f54922d.getDeviceData(context);
                }
            });
            try {
                iovationData = (C42822e) futureSubmit.get();
            } catch (InterruptedException | ExecutionException e14) {
                Log.e("TW", "Error during iovationData parallel collection, run sequentially", e14);
                iovationData = getIovationData(context);
            }
            try {
                deviceData = (C42822e) futureSubmit2.get();
            } catch (InterruptedException | ExecutionException e15) {
                Log.e("TW", "Error during deviceData parallel collection, run sequentially", e15);
                deviceData = getDeviceData(context);
            }
        } else {
            iovationData = getIovationData(context);
            deviceData = getDeviceData(context);
        }
        Diagnostics diagnostics = deviceData.f170660b;
        diagnostics.getDependencies().add(iovationData.f170660b);
        Status status = diagnostics.getErrors().isEmpty() ? Status.COMPLETE : Status.ERROR;
        TrustPayload trustPayload = new TrustPayload();
        trustPayload.getConfiguredDependencies().add(iovationData.f170659a);
        trustPayload.setDiagnostics(diagnostics);
        trustPayload.setDeviceInfo(deviceData.f170659a.f170659a);
        trustPayload.setExecutionContext(deviceData.f170659a.f170660b);
        trustPayload.setStatus(status);
        return trustPayload;
    }

    public String getCachedPayload() {
        return this.payloadStore.getStoredPayload();
    }

    public void getPayloadAsync(ClientConfig clientConfig, final Context context, final ClientCallback<String> clientCallback) {
        this.executorService.execute(new Runnable() { // from class: com.expedia.risk.trustwidget.service.a
            @Override // java.lang.Runnable
            public final void run() {
                clientCallback.call(this.f54917d.collectAndSavePayload(context, true));
            }
        });
    }

    public String getPayloadSync(ClientConfig clientConfig, Context context) {
        return collectAndSavePayload(context, false);
    }

    public void requestPayloadCollection(ClientConfig clientConfig, final Context context) {
        this.executorService.execute(new Runnable() { // from class: com.expedia.risk.trustwidget.service.d
            @Override // java.lang.Runnable
            public final void run() {
                this.f54924d.collectAndSavePayload(context, true);
            }
        });
    }
}
