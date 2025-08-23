package com.expedia.bookings.server;

import android.text.TextUtils;
import com.expedia.bookings.androidcommon.utils.IoUtils;
import com.expedia.bookings.androidcommon.utils.Log;
import com.expedia.cars.utils.ReqResponseLog;
import java.io.IOException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.GZIPInputStream;
import okhttp3.Response;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public abstract class JsonResponseHandler<T> implements ResponseHandler<T> {
    private static final int MAX_LINES = 20;
    private static final Pattern PATTERN_NEWLINE = Pattern.compile("\n");

    public abstract T handleJson(JSONObject jSONObject);

    @Override // com.expedia.bookings.server.ResponseHandler
    public T handleResponse(Response response) throws JSONException, IOException {
        JSONObject jSONObject;
        if (response != null && response.body() != null) {
            try {
                if (Log.isLoggingEnabled()) {
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append("HTTP " + response.code());
                    sb4.append("\n");
                    sb4.append(response.headers().toString());
                    Log.m40564v(sb4.toString());
                }
                String str = response.headers().get("Content-Encoding");
                String strString = (TextUtils.isEmpty(str) || !"gzip".equalsIgnoreCase(str)) ? response.body().string() : IoUtils.convertStreamToString(new GZIPInputStream(response.body().byteStream()));
                response.body().close();
                if (strString == null) {
                    Log.m40555e("JsonResponseHandler response string was null");
                    return null;
                }
                if (Log.isLoggingEnabled()) {
                    Log.m40564v("Response length: " + strString.length());
                }
                if (TextUtils.isEmpty(strString)) {
                    return handleJson(new JSONObject());
                }
                if (Log.isLoggingEnabled()) {
                    Log.m40564v("Response length: " + strString.length());
                    Matcher matcher = PATTERN_NEWLINE.matcher(strString);
                    int i14 = 0;
                    while (true) {
                        if (!matcher.find()) {
                            Log.dump("Response: " + strString, 0);
                            break;
                        }
                        i14++;
                        if (i14 > 20) {
                            Log.dump("Response: " + strString.substring(0, matcher.start()), 0);
                            Log.m40564v("<Response snipped for size>");
                            break;
                        }
                    }
                }
                if (strString.startsWith("[")) {
                    jSONObject = new JSONObject();
                    jSONObject.put(ReqResponseLog.KEY_RESPONSE, new JSONArray(strString));
                } else {
                    jSONObject = new JSONObject(strString);
                }
                return handleJson(jSONObject);
            } catch (IOException e14) {
                Log.m40558e("Server request failed.", e14);
            } catch (JSONException e15) {
                Log.m40558e("Could not parse server response.", e15);
            }
        }
        return null;
    }
}
