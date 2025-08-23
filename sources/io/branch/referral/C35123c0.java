package io.branch.referral;

import android.net.Uri;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: ReferringUrlUtility.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0013\u001a\u00020\r2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00110\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0015\u001a\u00020\rH\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0018\u0010\u000fJ\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u001f2\u0006\u0010\u0019\u001a\u00020\u0006H\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\bH\u0002¢\u0006\u0004\b\"\u0010#R \u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00110\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010$R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010%R\u0014\u0010(\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010'¨\u0006)"}, m122960d2 = {"Lio/branch/referral/c0;", "", "Lio/branch/referral/b0;", "prefHelper", "<init>", "(Lio/branch/referral/b0;)V", "", "urlString", "", "h", "(Ljava/lang/String;)V", "Lio/branch/referral/d0;", ReqResponseLog.KEY_REQUEST, "Lorg/json/JSONObject;", PhoneLaunchActivity.TAG, "(Lio/branch/referral/d0;)Lorg/json/JSONObject;", "", "Lio/branch/referral/q;", "urlQueryParameters", "i", "(Ljava/util/Map;)Lorg/json/JSONObject;", TypeaheadConstants.RESPONSE_FORMAT, "d", "(Lorg/json/JSONObject;)Ljava/util/Map;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "paramName", "", "g", "(Ljava/lang/String;)Z", "e", "(Ljava/lang/String;)Lio/branch/referral/q;", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;)J", "b", "()V", "Ljava/util/Map;", "Lio/branch/referral/b0;", "Ljava/text/SimpleDateFormat;", "Ljava/text/SimpleDateFormat;", "dateFormat", "Branch-SDK_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
/* renamed from: io.branch.referral.c0 */
/* loaded from: classes11.dex */
public final class C35123c0 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Map<String, BranchUrlQueryParameter> urlQueryParameters;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public C35121b0 prefHelper;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final SimpleDateFormat dateFormat;

    public C35123c0(@NotNull C35121b0 prefHelper) {
        Intrinsics.checkNotNullParameter(prefHelper, "prefHelper");
        this.dateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.getDefault());
        this.prefHelper = prefHelper;
        JSONObject jSONObjectM104814N = prefHelper.m104814N();
        Intrinsics.checkNotNullExpressionValue(jSONObjectM104814N, "prefHelper.referringURLQueryParameters");
        this.urlQueryParameters = m104972d(jSONObjectM104814N);
        m104970b();
    }

    /* renamed from: a */
    public final JSONObject m104969a(AbstractC35125d0 request) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if ((request instanceof C35133h0) || (request instanceof C35139k0)) {
            Map<String, BranchUrlQueryParameter> map = this.urlQueryParameters;
            EnumC35159v enumC35159v = EnumC35159v.Gclid;
            BranchUrlQueryParameter branchUrlQueryParameter = map.get(enumC35159v.m105251b());
            if (branchUrlQueryParameter != null && branchUrlQueryParameter.getValue() != null && !Intrinsics.m123810e(branchUrlQueryParameter.getValue(), "bnc_no_value")) {
                long time = new Date().getTime();
                Date timestamp = branchUrlQueryParameter.getTimestamp();
                Long lValueOf = timestamp != null ? Long.valueOf(timestamp.getTime()) : null;
                long validityWindow = branchUrlQueryParameter.getValidityWindow() * 1000;
                if (lValueOf != null) {
                    if (branchUrlQueryParameter.getValidityWindow() != 0 && time >= lValueOf.longValue() + validityWindow) {
                        this.urlQueryParameters.remove(enumC35159v.m105251b());
                        this.prefHelper.m104802G0(m104977i(this.urlQueryParameters));
                        return jSONObject;
                    }
                    jSONObject.put(enumC35159v.m105251b(), branchUrlQueryParameter.getValue());
                    if (request instanceof C35139k0) {
                        jSONObject.put(EnumC35159v.IsDeeplinkGclid.m105251b(), branchUrlQueryParameter.getIsDeepLink());
                    }
                    branchUrlQueryParameter.m105213f(false);
                    this.prefHelper.m104802G0(m104977i(this.urlQueryParameters));
                }
            }
        }
        return jSONObject;
    }

    /* renamed from: b */
    public final void m104970b() {
        String strM104811L;
        Map<String, BranchUrlQueryParameter> map = this.urlQueryParameters;
        EnumC35159v enumC35159v = EnumC35159v.Gclid;
        BranchUrlQueryParameter branchUrlQueryParameter = map.get(enumC35159v.m105251b());
        if ((branchUrlQueryParameter != null ? branchUrlQueryParameter.getValue() : null) != null || (strM104811L = this.prefHelper.m104811L()) == null || Intrinsics.m123810e(strM104811L, "bnc_no_value")) {
            return;
        }
        BranchUrlQueryParameter branchUrlQueryParameter2 = new BranchUrlQueryParameter(enumC35159v.m105251b(), strM104811L, new Date(), false, this.prefHelper.m104813M());
        Map<String, BranchUrlQueryParameter> map2 = this.urlQueryParameters;
        String strM105251b = enumC35159v.m105251b();
        Intrinsics.checkNotNullExpressionValue(strM105251b, "Gclid.key");
        map2.put(strM105251b, branchUrlQueryParameter2);
        this.prefHelper.m104802G0(m104977i(this.urlQueryParameters));
        this.prefHelper.m104829b();
        C35134i.m105076l("Updated old Gclid (" + strM104811L + ") to new BranchUrlQueryParameter (" + branchUrlQueryParameter2 + ')');
    }

    /* renamed from: c */
    public final long m104971c(String paramName) {
        if (Intrinsics.m123810e(paramName, EnumC35159v.Gclid.m105251b())) {
            return this.prefHelper.m104813M() / 1000;
        }
        return 0L;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x008c A[Catch: JSONException -> 0x004e, TryCatch #2 {JSONException -> 0x004e, blocks: (B:3:0x0014, B:4:0x0018, B:6:0x001e, B:8:0x0046, B:11:0x0050, B:13:0x0056, B:15:0x005c, B:23:0x0086, B:25:0x008c, B:26:0x0093, B:28:0x0099, B:30:0x00a5, B:32:0x00ab, B:29:0x00a1, B:21:0x006b), top: B:40:0x0014 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0099 A[Catch: JSONException -> 0x004e, TryCatch #2 {JSONException -> 0x004e, blocks: (B:3:0x0014, B:4:0x0018, B:6:0x001e, B:8:0x0046, B:11:0x0050, B:13:0x0056, B:15:0x005c, B:23:0x0086, B:25:0x008c, B:26:0x0093, B:28:0x0099, B:30:0x00a5, B:32:0x00ab, B:29:0x00a1, B:21:0x006b), top: B:40:0x0014 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a1 A[Catch: JSONException -> 0x004e, TryCatch #2 {JSONException -> 0x004e, blocks: (B:3:0x0014, B:4:0x0018, B:6:0x001e, B:8:0x0046, B:11:0x0050, B:13:0x0056, B:15:0x005c, B:23:0x0086, B:25:0x008c, B:26:0x0093, B:28:0x0099, B:30:0x00a5, B:32:0x00ab, B:29:0x00a1, B:21:0x006b), top: B:40:0x0014 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ab A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0018 A[SYNTHETIC] */
    @org.jetbrains.annotations.NotNull
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Map<java.lang.String, io.branch.referral.BranchUrlQueryParameter> m104972d(@org.jetbrains.annotations.NotNull org.json.JSONObject r19) throws org.json.JSONException {
        /*
            r18 = this;
            r1 = r19
            java.lang.String r2 = "isDeeplink"
            java.lang.String r3 = "validityWindow"
            java.lang.String r4 = "timestamp"
            java.lang.String r5 = "value"
            java.lang.String r0 = "json"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.util.LinkedHashMap r6 = new java.util.LinkedHashMap
            r6.<init>()
            java.util.Iterator r7 = r1.keys()     // Catch: org.json.JSONException -> L4e
        L18:
            boolean r0 = r7.hasNext()     // Catch: org.json.JSONException -> L4e
            if (r0 == 0) goto Lc8
            java.lang.Object r0 = r7.next()     // Catch: org.json.JSONException -> L4e
            java.lang.String r0 = (java.lang.String) r0     // Catch: org.json.JSONException -> L4e
            org.json.JSONObject r8 = r1.getJSONObject(r0)     // Catch: org.json.JSONException -> L4e
            io.branch.referral.q r9 = new io.branch.referral.q     // Catch: org.json.JSONException -> L4e
            r16 = 31
            r17 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r9.<init>(r10, r11, r12, r13, r14, r16, r17)     // Catch: org.json.JSONException -> L4e
            java.lang.String r0 = "name"
            java.lang.String r0 = r8.getString(r0)     // Catch: org.json.JSONException -> L4e
            r9.m105214g(r0)     // Catch: org.json.JSONException -> L4e
            boolean r0 = r8.has(r5)     // Catch: org.json.JSONException -> L4e
            if (r0 == 0) goto L50
            java.lang.String r0 = r8.getString(r5)     // Catch: org.json.JSONException -> L4e
            r9.m105217j(r0)     // Catch: org.json.JSONException -> L4e
            goto L50
        L4e:
            r0 = move-exception
            goto Lb0
        L50:
            boolean r0 = r8.has(r4)     // Catch: org.json.JSONException -> L4e
            if (r0 == 0) goto L84
            java.lang.String r0 = r8.getString(r4)     // Catch: org.json.JSONException -> L4e java.text.ParseException -> L68
            r10 = r18
            java.text.SimpleDateFormat r11 = r10.dateFormat     // Catch: org.json.JSONException -> L4e java.text.ParseException -> L66
            java.util.Date r0 = r11.parse(r0)     // Catch: org.json.JSONException -> L4e java.text.ParseException -> L66
            r9.m105215h(r0)     // Catch: org.json.JSONException -> L4e java.text.ParseException -> L66
            goto L86
        L66:
            r0 = move-exception
            goto L6b
        L68:
            r0 = move-exception
            r10 = r18
        L6b:
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch: org.json.JSONException -> L4e
            r11.<init>()     // Catch: org.json.JSONException -> L4e
            java.lang.String r12 = "Caught JSONException when parsing referring URL query parameter timestamp "
            r11.append(r12)     // Catch: org.json.JSONException -> L4e
            java.lang.String r0 = r0.getMessage()     // Catch: org.json.JSONException -> L4e
            r11.append(r0)     // Catch: org.json.JSONException -> L4e
            java.lang.String r0 = r11.toString()     // Catch: org.json.JSONException -> L4e
            io.branch.referral.C35134i.m105068b(r0)     // Catch: org.json.JSONException -> L4e
            goto L86
        L84:
            r10 = r18
        L86:
            boolean r0 = r8.has(r3)     // Catch: org.json.JSONException -> L4e
            if (r0 == 0) goto L93
            long r11 = r8.getLong(r3)     // Catch: org.json.JSONException -> L4e
            r9.m105216i(r11)     // Catch: org.json.JSONException -> L4e
        L93:
            boolean r0 = r8.has(r2)     // Catch: org.json.JSONException -> L4e
            if (r0 == 0) goto La1
            boolean r0 = r8.getBoolean(r2)     // Catch: org.json.JSONException -> L4e
            r9.m105213f(r0)     // Catch: org.json.JSONException -> L4e
            goto La5
        La1:
            r0 = 0
            r9.m105213f(r0)     // Catch: org.json.JSONException -> L4e
        La5:
            java.lang.String r0 = r9.getName()     // Catch: org.json.JSONException -> L4e
            if (r0 == 0) goto L18
            r6.put(r0, r9)     // Catch: org.json.JSONException -> L4e
            goto L18
        Lb0:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Caught JSONException when deserializing JSON for referring URL query parameters "
            r1.append(r2)
            java.lang.String r0 = r0.getMessage()
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            io.branch.referral.C35134i.m105068b(r0)
        Lc8:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io.branch.referral.C35123c0.m104972d(org.json.JSONObject):java.util.Map");
    }

    /* renamed from: e */
    public final BranchUrlQueryParameter m104973e(String paramName) {
        BranchUrlQueryParameter branchUrlQueryParameter = this.urlQueryParameters.get(paramName);
        return branchUrlQueryParameter == null ? new BranchUrlQueryParameter(paramName, null, null, false, 0L, 30, null) : branchUrlQueryParameter;
    }

    @NotNull
    /* renamed from: f */
    public final JSONObject m104974f(@NotNull AbstractC35125d0 request) {
        Intrinsics.checkNotNullParameter(request, "request");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        JSONObject jSONObjectM104969a = m104969a(request);
        if (jSONObjectM104969a.length() > 0) {
            Iterator<String> itKeys = jSONObjectM104969a.keys();
            while (itKeys.hasNext()) {
                String key = itKeys.next();
                Intrinsics.checkNotNullExpressionValue(key, "key");
                Object obj = jSONObjectM104969a.get(key);
                Intrinsics.checkNotNullExpressionValue(obj, "gclid.get(key)");
                linkedHashMap.put(key, obj);
            }
        }
        return new JSONObject(linkedHashMap);
    }

    /* renamed from: g */
    public final boolean m104975g(String paramName) {
        String lowerCase = paramName.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        return C41062e.m123518e(EnumC35159v.Gclid.m105251b()).contains(lowerCase);
    }

    /* renamed from: h */
    public final void m104976h(@NotNull String urlString) {
        Intrinsics.checkNotNullParameter(urlString, "urlString");
        if (C35122c.m104877S().m104935l0()) {
            C35134i.m105067a("Skipping referring URL query parameter parsing due to disabled tracking.");
            return;
        }
        Uri uri = Uri.parse(urlString);
        if (!uri.isHierarchical()) {
            C35134i.m105067a("Skipping referring URL query parameter parsing because the URI is not hierarchical. URI: " + urlString);
            return;
        }
        for (String originalParamName : uri.getQueryParameterNames()) {
            Intrinsics.checkNotNullExpressionValue(originalParamName, "originalParamName");
            String lowerCase = originalParamName.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
            String queryParameter = uri.getQueryParameter(originalParamName);
            C35134i.m105076l("Found URL Query Parameter - Key: " + lowerCase + ", Value: " + queryParameter);
            if (m104975g(lowerCase)) {
                BranchUrlQueryParameter branchUrlQueryParameterM104973e = m104973e(lowerCase);
                branchUrlQueryParameterM104973e.m105217j(queryParameter);
                branchUrlQueryParameterM104973e.m105215h(new Date());
                branchUrlQueryParameterM104973e.m105213f(true);
                if (branchUrlQueryParameterM104973e.getValidityWindow() == 0) {
                    branchUrlQueryParameterM104973e.m105216i(m104971c(lowerCase));
                }
                this.urlQueryParameters.put(lowerCase, branchUrlQueryParameterM104973e);
            }
        }
        this.prefHelper.m104802G0(m104977i(this.urlQueryParameters));
        C35134i.m105076l("Current referringURLQueryParameters: " + this.prefHelper.m104814N());
    }

    @NotNull
    /* renamed from: i */
    public final JSONObject m104977i(@NotNull Map<String, BranchUrlQueryParameter> urlQueryParameters) throws JSONException {
        Intrinsics.checkNotNullParameter(urlQueryParameters, "urlQueryParameters");
        JSONObject jSONObject = new JSONObject();
        try {
            for (BranchUrlQueryParameter branchUrlQueryParameter : urlQueryParameters.values()) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("name", branchUrlQueryParameter.getName());
                Object value = branchUrlQueryParameter.getValue();
                if (value == null) {
                    value = JSONObject.NULL;
                }
                jSONObject2.put("value", value);
                Date timestamp = branchUrlQueryParameter.getTimestamp();
                jSONObject2.put("timestamp", timestamp != null ? this.dateFormat.format(timestamp) : null);
                jSONObject2.put("isDeeplink", branchUrlQueryParameter.getIsDeepLink());
                jSONObject2.put("validityWindow", branchUrlQueryParameter.getValidityWindow());
                jSONObject.put(String.valueOf(branchUrlQueryParameter.getName()), jSONObject2);
            }
            return jSONObject;
        } catch (JSONException e14) {
            C35134i.m105068b("Caught JSONException when serializing JSON for referring URL query parameters " + e14.getMessage());
            return jSONObject;
        }
    }
}
