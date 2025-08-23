package io.ably.lib.types;

import io.ably.lib.http.HttpConstants;
import io.ably.lib.http.HttpCore;
import io.ably.lib.util.Serialisation;
import java.io.UnsupportedEncodingException;

/* loaded from: classes11.dex */
public class StatsReader {
    public static HttpCore.BodyHandler<Stats> statsResponseHandler = new HttpCore.BodyHandler<Stats>() { // from class: io.ably.lib.types.StatsReader.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // io.ably.lib.http.HttpCore.BodyHandler
        public Stats[] handleResponseBody(String str, byte[] bArr) throws AblyException {
            if (HttpConstants.ContentTypes.JSON.equals(str)) {
                return StatsReader.readJson(bArr);
            }
            return null;
        }
    };

    public static Stats[] readJson(byte[] bArr) throws AblyException {
        try {
            return readJson(new String(bArr, "UTF-8"));
        } catch (UnsupportedEncodingException e14) {
            throw AblyException.fromThrowable(e14);
        }
    }

    public static Stats[] readJson(String str) throws AblyException {
        return (Stats[]) Serialisation.gson.m53906l(str, Stats[].class);
    }
}
