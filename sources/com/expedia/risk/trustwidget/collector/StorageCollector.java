package com.expedia.risk.trustwidget.collector;

import android.content.Context;
import android.os.Environment;
import com.expedia.risk.trustwidget.model.deviceinfo.DeviceInfo;
import com.expedia.risk.trustwidget.model.deviceinfo.Storage;

/* loaded from: classes6.dex */
public class StorageCollector implements Collector<DeviceInfo> {
    @Override // com.expedia.risk.trustwidget.collector.Collector
    public void collectAndSet(Context context, DeviceInfo deviceInfo) {
        Storage storage = new Storage();
        storage.setExternalStorageIsEmulated(Environment.isExternalStorageEmulated());
        storage.setExternalStorageIsRemovable(Environment.isExternalStorageRemovable());
        storage.setExternalStorageState(Environment.getExternalStorageState());
        deviceInfo.setStorage(storage);
    }
}
