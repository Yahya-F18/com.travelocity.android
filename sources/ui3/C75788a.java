package ui3;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;
import qi3.C62462k;

/* compiled from: ErrorReportData.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0001\u0010B\u0013\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bJ\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0000H\u0086\u0002¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0014\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0013R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u0013R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0011\u0010\u001d\u001a\u00020\u001a8F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010 \u001a\u0004\u0018\u00010\u001e8F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u001f¨\u0006!"}, m122960d2 = {"Lui3/a;", "", "", GrowthMobileProviderImpl.MESSAGE, "<init>", "(Ljava/lang/String;)V", "Ljava/io/File;", "file", "(Ljava/io/File;)V", "data", "", "b", "(Lui3/a;)I", "", "e", "()V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "toString", "()Ljava/lang/String;", "Ljava/lang/String;", "filename", "errorMessage", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/Long;", "timestamp", "", "d", "()Z", "isValid", "Lorg/json/JSONObject;", "()Lorg/json/JSONObject;", "parameters", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: ui3.a */
/* loaded from: classes8.dex */
public final class C75788a {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public String filename;

    /* renamed from: b, reason: from kotlin metadata */
    public String errorMessage;

    /* renamed from: c, reason: from kotlin metadata */
    public Long timestamp;

    public C75788a(String str) {
        this.timestamp = Long.valueOf(System.currentTimeMillis() / 1000);
        this.errorMessage = str;
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("error_log_");
        Long l14 = this.timestamp;
        if (l14 == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
        }
        stringBuffer.append(l14.longValue());
        stringBuffer.append(".json");
        String string = stringBuffer.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuffer()\n            .append(InstrumentUtility.ERROR_REPORT_PREFIX)\n            .append(timestamp as Long)\n            .append(\".json\")\n            .toString()");
        this.filename = string;
    }

    /* renamed from: a */
    public final void m237431a() {
        C62462k c62462k = C62462k.f248855a;
        C62462k.m194570d(this.filename);
    }

    /* renamed from: b */
    public final int m237432b(@NotNull C75788a data) {
        Intrinsics.checkNotNullParameter(data, "data");
        Long l14 = this.timestamp;
        if (l14 == null) {
            return -1;
        }
        long jLongValue = l14.longValue();
        Long l15 = data.timestamp;
        if (l15 == null) {
            return 1;
        }
        return Intrinsics.m123815j(l15.longValue(), jLongValue);
    }

    /* renamed from: c */
    public final JSONObject m237433c() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            Long l14 = this.timestamp;
            if (l14 != null) {
                jSONObject.put("timestamp", l14);
            }
            jSONObject.put("error_message", this.errorMessage);
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }

    /* renamed from: d */
    public final boolean m237434d() {
        return (this.errorMessage == null || this.timestamp == null) ? false : true;
    }

    /* renamed from: e */
    public final void m237435e() {
        if (m237434d()) {
            C62462k c62462k = C62462k.f248855a;
            C62462k.m194585s(this.filename, toString());
        }
    }

    @NotNull
    public String toString() throws JSONException {
        JSONObject jSONObjectM237433c = m237433c();
        if (jSONObjectM237433c == null) {
            return super.toString();
        }
        String string = jSONObjectM237433c.toString();
        Intrinsics.checkNotNullExpressionValue(string, "params.toString()");
        return string;
    }

    public C75788a(@NotNull File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        String name = file.getName();
        Intrinsics.checkNotNullExpressionValue(name, "file.name");
        this.filename = name;
        JSONObject jSONObjectM194583q = C62462k.m194583q(name, true);
        if (jSONObjectM194583q != null) {
            this.timestamp = Long.valueOf(jSONObjectM194583q.optLong("timestamp", 0L));
            this.errorMessage = jSONObjectM194583q.optString("error_message", null);
        }
    }
}
