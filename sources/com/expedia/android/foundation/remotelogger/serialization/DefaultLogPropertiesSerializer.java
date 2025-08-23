package com.expedia.android.foundation.remotelogger.serialization;

import com.expedia.android.foundation.remotelogger.model.JsonProperties;
import com.expedia.android.foundation.remotelogger.model.KeyValue;
import com.expedia.android.foundation.remotelogger.model.KeyValueProperties;
import com.expedia.android.foundation.remotelogger.model.Properties;
import com.expedia.android.foundation.remotelogger.serialization.model.LogPropertiesSerializer;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: DefaultLogPropertiesSerializer.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005H\u0016R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, m122960d2 = {"Lcom/expedia/android/foundation/remotelogger/serialization/DefaultLogPropertiesSerializer;", "Lcom/expedia/android/foundation/remotelogger/serialization/model/LogPropertiesSerializer;", "()V", "serializer", "Lcom/expedia/android/foundation/remotelogger/serialization/DefaultJsonSerializer;", "Lcom/expedia/android/foundation/remotelogger/model/Properties;", "serialize", "Lorg/json/JSONObject;", "t", "remote-logger_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class DefaultLogPropertiesSerializer implements LogPropertiesSerializer {

    @NotNull
    private final DefaultJsonSerializer<Properties> serializer = new DefaultJsonSerializer<>();

    @Override // com.expedia.android.foundation.remotelogger.serialization.model.JsonSerializer
    @NotNull
    public JSONObject serialize(@NotNull Properties t14) throws JSONException {
        Intrinsics.checkNotNullParameter(t14, "t");
        if (!(t14 instanceof KeyValueProperties)) {
            return t14 instanceof JsonProperties ? ((JsonProperties) t14).getJsonObject() : this.serializer.serialize(t14);
        }
        JSONObject jSONObject = new JSONObject();
        Iterator<T> it = ((KeyValueProperties) t14).getKeyValues().iterator();
        while (it.hasNext()) {
            KeyValue keyValue = (KeyValue) it.next();
            jSONObject.put(keyValue.getKey(), keyValue.getValue());
        }
        return jSONObject;
    }
}
