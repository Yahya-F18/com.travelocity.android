package ok3;

import android.util.JsonReader;
import android.util.JsonToken;
import androidx.annotation.NonNull;
import java.io.IOException;
import java.io.Reader;

/* compiled from: LogResponse.java */
/* renamed from: ok3.v */
/* loaded from: classes10.dex */
public abstract class AbstractC57862v {
    /* renamed from: a */
    public static AbstractC57862v m181066a(long j14) {
        return new C57852l(j14);
    }

    @NonNull
    /* renamed from: b */
    public static AbstractC57862v m181067b(@NonNull Reader reader) throws IOException {
        JsonReader jsonReader = new JsonReader(reader);
        try {
            jsonReader.beginObject();
            while (jsonReader.hasNext()) {
                if (jsonReader.nextName().equals("nextRequestWaitMillis")) {
                    return jsonReader.peek() == JsonToken.STRING ? m181066a(Long.parseLong(jsonReader.nextString())) : m181066a(jsonReader.nextLong());
                }
                jsonReader.skipValue();
            }
            throw new IOException("Response is missing nextRequestWaitMillis field.");
        } finally {
            jsonReader.close();
        }
    }

    /* renamed from: c */
    public abstract long mo181047c();
}
