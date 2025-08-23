package com.expedia.android.foundation.remotelogger.serialization;

import com.expedia.android.foundation.remotelogger.model.GlobalProperties;
import com.expedia.android.foundation.remotelogger.serialization.model.GlobalPropertiesSerializer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* compiled from: DefaultGlobalPropertiesSerializer.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005H\u0016R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, m122960d2 = {"Lcom/expedia/android/foundation/remotelogger/serialization/DefaultGlobalPropertiesSerializer;", "Lcom/expedia/android/foundation/remotelogger/serialization/model/GlobalPropertiesSerializer;", "()V", "serializer", "Lcom/expedia/android/foundation/remotelogger/serialization/DefaultJsonSerializer;", "Lcom/expedia/android/foundation/remotelogger/model/GlobalProperties;", "serialize", "Lorg/json/JSONObject;", "t", "remote-logger_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class DefaultGlobalPropertiesSerializer implements GlobalPropertiesSerializer {

    @NotNull
    private final DefaultJsonSerializer<GlobalProperties> serializer = new DefaultJsonSerializer<>();

    @Override // com.expedia.android.foundation.remotelogger.serialization.model.JsonSerializer
    @NotNull
    public JSONObject serialize(@NotNull GlobalProperties t14) {
        Intrinsics.checkNotNullParameter(t14, "t");
        return this.serializer.serialize(t14);
    }
}
