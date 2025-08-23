package hi3;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.facebook.C18749v;
import com.facebook.GraphRequest;
import com.google.android.gms.fido.fido2.api.common.DevicePublicKeyStringDef;
import com.google.android.libraries.places.api.model.PlaceTypes;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import fi3.C27328a;
import gi3.AsyncTaskC30164k;
import hi3.C32186f;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import ki3.C40538e;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.IntIterator;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.C41123b;
import kotlin.ranges.IntRange;
import kotlin.text.C41405k;
import kotlin.text.StringsKt;
import oi3.C57569k0;
import oi3.C57570l;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import ti3.C72602a;

/* compiled from: ModelManager.kt */
@Metadata(m122959d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001:\u00029-B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ;\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000bH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0011\u0010\u001e\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0004H\u0002¢\u0006\u0004\b \u0010\u0003J\u001b\u0010#\u001a\u0004\u0018\u00010\f2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0004\b#\u0010$J'\u0010(\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u000b2\u0006\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020\fH\u0002¢\u0006\u0004\b(\u0010)J'\u0010*\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u000b2\u0006\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020\fH\u0002¢\u0006\u0004\b*\u0010)R\"\u0010/\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0004\u0012\u00020,0+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u001a\u00103\u001a\b\u0012\u0004\u0012\u00020\u000e008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u001a\u00105\u001a\b\u0012\u0004\u0012\u00020\u000e008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00102R\u0014\u00108\u001a\u00020\u00148BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b6\u00107¨\u0006:"}, m122960d2 = {"Lhi3/f;", "", "<init>", "()V", "", PhoneLaunchActivity.TAG, "Lhi3/f$a;", "task", "Ljava/io/File;", "l", "(Lhi3/f$a;)Ljava/io/File;", "", "", "denses", "", "texts", "q", "(Lhi3/f$a;[[F[Ljava/lang/String;)[Ljava/lang/String;", "", "timestamp", "", "n", "(J)Z", "Lorg/json/JSONObject;", "models", "e", "(Lorg/json/JSONObject;)V", "jsonObject", "p", "(Lorg/json/JSONObject;)Lorg/json/JSONObject;", "k", "()Lorg/json/JSONObject;", "h", "Lorg/json/JSONArray;", "jsonArray", "o", "(Lorg/json/JSONArray;)[F", "Lhi3/a;", "res", "thresholds", "s", "(Lhi3/a;[F)[Ljava/lang/String;", "r", "", "Lhi3/f$b;", "b", "Ljava/util/Map;", "taskHandlers", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/List;", "MTML_SUGGESTED_EVENTS_PREDICTION", "d", "MTML_INTEGRITY_DETECT_PREDICTION", "m", "()Z", "isLocaleEnglish", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: hi3.f */
/* loaded from: classes7.dex */
public final class C32186f {

    /* renamed from: a */
    @NotNull
    public static final C32186f f121000a = new C32186f();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Map<String, b> taskHandlers = new ConcurrentHashMap();

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<String> MTML_SUGGESTED_EVENTS_PREDICTION = C41063f.m123530q("other", "fb_mobile_complete_registration", "fb_mobile_add_to_cart", "fb_mobile_purchase", "fb_mobile_initiated_checkout");

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<String> MTML_INTEGRITY_DETECT_PREDICTION = C41063f.m123530q(DevicePublicKeyStringDef.NONE, PlaceTypes.ADDRESS, PlaceTypes.HEALTH);

    /* compiled from: ModelManager.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\u0006j\u0002\b\bj\u0002\b\t¨\u0006\n"}, m122960d2 = {"Lhi3/f$a;", "", "<init>", "(Ljava/lang/String;I)V", "", "b", "()Ljava/lang/String;", "i", "d", "e", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: hi3.f$a */
    public enum a {
        MTML_INTEGRITY_DETECT,
        MTML_APP_EVENT_PREDICTION;

        /* compiled from: ModelManager.kt */
        @Metadata(m122961k = 3, m122962mv = {1, 5, 1}, m122964xi = 48)
        /* renamed from: hi3.f$a$a, reason: collision with other inner class name */
        public /* synthetic */ class C89759a {

            /* renamed from: a */
            public static final /* synthetic */ int[] f121007a;

            static {
                int[] iArr = new int[a.valuesCustom().length];
                iArr[a.MTML_INTEGRITY_DETECT.ordinal()] = 1;
                iArr[a.MTML_APP_EVENT_PREDICTION.ordinal()] = 2;
                f121007a = iArr;
            }
        }

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static a[] valuesCustom() {
            a[] aVarArrValuesCustom = values();
            return (a[]) Arrays.copyOf(aVarArrValuesCustom, aVarArrValuesCustom.length);
        }

        @NotNull
        /* renamed from: b */
        public final String m95288b() {
            int i14 = C89759a.f121007a[ordinal()];
            if (i14 == 1) {
                return "integrity_detect";
            }
            if (i14 == 2) {
                return "app_event_pred";
            }
            throw new NoWhenBranchMatchedException();
        }

        @NotNull
        /* renamed from: i */
        public final String m95289i() {
            int i14 = C89759a.f121007a[ordinal()];
            if (i14 == 1) {
                return "MTML_INTEGRITY_DETECT";
            }
            if (i14 == 2) {
                return "MTML_APP_EVENT_PRED";
            }
            throw new NoWhenBranchMatchedException();
        }
    }

    /* compiled from: ModelManager.kt */
    @Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 /2\u00020\u0001:\u0001\u0010B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00002\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0011\u001a\u0004\b\u0016\u0010\u0013\"\u0004\b\u0017\u0010\u0015R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0011\u001a\u0004\b\u0019\u0010\u0013\"\u0004\b\u001a\u0010\u0015R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R$\u0010+\u001a\u0004\u0018\u00010&8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010'\u001a\u0004\b\u001b\u0010(\"\u0004\b)\u0010*R$\u00101\u001a\u0004\u0018\u00010,8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010-\u001a\u0004\b\u0018\u0010.\"\u0004\b/\u00100R\u0018\u0010\r\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u00102¨\u00063"}, m122960d2 = {"Lhi3/f$b;", "", "", "useCase", "assetUri", "ruleUri", "", "versionId", "", "thresholds", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I[F)V", "Ljava/lang/Runnable;", "onPostExecute", "j", "(Ljava/lang/Runnable;)Lhi3/f$b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "g", "()Ljava/lang/String;", "setUseCase", "(Ljava/lang/String;)V", "b", "setAssetUri", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "setRuleUri", "d", "I", "h", "()I", "setVersionId", "(I)V", "[F", PhoneLaunchActivity.TAG, "()[F", "setThresholds", "([F)V", "Ljava/io/File;", "Ljava/io/File;", "()Ljava/io/File;", "k", "(Ljava/io/File;)V", "ruleFile", "Lhi3/b;", "Lhi3/b;", "()Lhi3/b;", "i", "(Lhi3/b;)V", "model", "Ljava/lang/Runnable;", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: hi3.f$b */
    public static final class b {

        /* renamed from: i, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public String useCase;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public String assetUri;

        /* renamed from: c, reason: from kotlin metadata */
        public String ruleUri;

        /* renamed from: d, reason: from kotlin metadata */
        public int versionId;

        /* renamed from: e, reason: from kotlin metadata */
        public float[] thresholds;

        /* renamed from: f, reason: from kotlin metadata */
        public File ruleFile;

        /* renamed from: g, reason: from kotlin metadata */
        public C32182b model;

        /* renamed from: h, reason: from kotlin metadata */
        public Runnable onPostExecute;

        /* compiled from: ModelManager.kt */
        @Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\n¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J)\u0010\u0019\u001a\u00020\f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lhi3/f$b$a;", "", "<init>", "()V", "Lorg/json/JSONObject;", TypeaheadConstants.RESPONSE_FORMAT, "Lhi3/f$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lorg/json/JSONObject;)Lhi3/f$b;", "master", "", "slaves", "", PhoneLaunchActivity.TAG, "(Lhi3/f$b;Ljava/util/List;)V", "", "useCase", "", "versionId", "d", "(Ljava/lang/String;I)V", "uri", "name", "Lgi3/k$a;", "onComplete", "e", "(Ljava/lang/String;Ljava/lang/String;Lgi3/k$a;)V", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
        /* renamed from: hi3.f$b$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* renamed from: g */
            public static final void m95303g(List slaves, File file) {
                Intrinsics.checkNotNullParameter(slaves, "$slaves");
                Intrinsics.checkNotNullParameter(file, "file");
                final C32182b c32182bM95266a = C32182b.INSTANCE.m95266a(file);
                if (c32182bM95266a != null) {
                    Iterator it = slaves.iterator();
                    while (it.hasNext()) {
                        final b bVar = (b) it.next();
                        b.INSTANCE.m95307e(bVar.getRuleUri(), bVar.getUseCase() + '_' + bVar.getVersionId() + "_rule", new AsyncTaskC30164k.a() { // from class: hi3.h
                            @Override // gi3.AsyncTaskC30164k.a
                            /* renamed from: a */
                            public final void mo90030a(File file2) {
                                C32186f.b.Companion.m95304h(bVar, c32182bM95266a, file2);
                            }
                        });
                    }
                }
            }

            /* renamed from: h */
            public static final void m95304h(b slave, C32182b c32182b, File file) {
                Intrinsics.checkNotNullParameter(slave, "$slave");
                Intrinsics.checkNotNullParameter(file, "file");
                slave.m95298i(c32182b);
                slave.m95300k(file);
                Runnable runnable = slave.onPostExecute;
                if (runnable == null) {
                    return;
                }
                runnable.run();
            }

            /* renamed from: c */
            public final b m95305c(JSONObject json) throws JSONException {
                if (json == null) {
                    return null;
                }
                try {
                    String useCase = json.getString("use_case");
                    String assetUri = json.getString("asset_uri");
                    String strOptString = json.optString("rules_uri", null);
                    int i14 = json.getInt("version_id");
                    float[] fArrM95271d = C32186f.m95271d(C32186f.f121000a, json.getJSONArray("thresholds"));
                    Intrinsics.checkNotNullExpressionValue(useCase, "useCase");
                    Intrinsics.checkNotNullExpressionValue(assetUri, "assetUri");
                    return new b(useCase, assetUri, strOptString, i14, fArrM95271d);
                } catch (Exception unused) {
                    return null;
                }
            }

            /* renamed from: d */
            public final void m95306d(String useCase, int versionId) {
                File[] fileArrListFiles;
                File fileM95321a = C32190j.m95321a();
                if (fileM95321a == null || (fileArrListFiles = fileM95321a.listFiles()) == null || fileArrListFiles.length == 0) {
                    return;
                }
                String str = useCase + '_' + versionId;
                int length = fileArrListFiles.length;
                int i14 = 0;
                while (i14 < length) {
                    File file = fileArrListFiles[i14];
                    i14++;
                    String name = file.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "name");
                    if (C41405k.m130413P(name, useCase, false, 2, null) && !C41405k.m130413P(name, str, false, 2, null)) {
                        file.delete();
                    }
                }
            }

            /* renamed from: e */
            public final void m95307e(String uri, String name, AsyncTaskC30164k.a onComplete) {
                File file = new File(C32190j.m95321a(), name);
                if (uri == null || file.exists()) {
                    onComplete.mo90030a(file);
                } else {
                    new AsyncTaskC30164k(uri, file, onComplete).execute(new String[0]);
                }
            }

            /* renamed from: f */
            public final void m95308f(@NotNull b master, @NotNull final List<b> slaves) {
                Intrinsics.checkNotNullParameter(master, "master");
                Intrinsics.checkNotNullParameter(slaves, "slaves");
                m95306d(master.getUseCase(), master.getVersionId());
                m95307e(master.getAssetUri(), master.getUseCase() + '_' + master.getVersionId(), new AsyncTaskC30164k.a() { // from class: hi3.g
                    @Override // gi3.AsyncTaskC30164k.a
                    /* renamed from: a */
                    public final void mo90030a(File file) {
                        C32186f.b.Companion.m95303g(slaves, file);
                    }
                });
            }

            public Companion() {
            }
        }

        public b(@NotNull String useCase, @NotNull String assetUri, String str, int i14, float[] fArr) {
            Intrinsics.checkNotNullParameter(useCase, "useCase");
            Intrinsics.checkNotNullParameter(assetUri, "assetUri");
            this.useCase = useCase;
            this.assetUri = assetUri;
            this.ruleUri = str;
            this.versionId = i14;
            this.thresholds = fArr;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getAssetUri() {
            return this.assetUri;
        }

        /* renamed from: c, reason: from getter */
        public final C32182b getModel() {
            return this.model;
        }

        /* renamed from: d, reason: from getter */
        public final File getRuleFile() {
            return this.ruleFile;
        }

        /* renamed from: e, reason: from getter */
        public final String getRuleUri() {
            return this.ruleUri;
        }

        /* renamed from: f, reason: from getter */
        public final float[] getThresholds() {
            return this.thresholds;
        }

        @NotNull
        /* renamed from: g, reason: from getter */
        public final String getUseCase() {
            return this.useCase;
        }

        /* renamed from: h, reason: from getter */
        public final int getVersionId() {
            return this.versionId;
        }

        /* renamed from: i */
        public final void m95298i(C32182b c32182b) {
            this.model = c32182b;
        }

        @NotNull
        /* renamed from: j */
        public final b m95299j(Runnable onPostExecute) {
            this.onPostExecute = onPostExecute;
            return this;
        }

        /* renamed from: k */
        public final void m95300k(File file) {
            this.ruleFile = file;
        }
    }

    /* compiled from: ModelManager.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: hi3.f$c */
    public /* synthetic */ class c {

        /* renamed from: a */
        public static final /* synthetic */ int[] f121017a;

        static {
            int[] iArr = new int[a.valuesCustom().length];
            iArr[a.MTML_APP_EVENT_PREDICTION.ordinal()] = 1;
            iArr[a.MTML_INTEGRITY_DETECT.ordinal()] = 2;
            f121017a = iArr;
        }
    }

    /* renamed from: d */
    public static final /* synthetic */ float[] m95271d(C32186f c32186f, JSONArray jSONArray) {
        if (C72602a.m228783d(C32186f.class)) {
            return null;
        }
        try {
            return c32186f.m95283o(jSONArray);
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C32186f.class);
            return null;
        }
    }

    @JvmStatic
    /* renamed from: f */
    public static final void m95272f() {
        if (C72602a.m228783d(C32186f.class)) {
            return;
        }
        try {
            C57569k0 c57569k0 = C57569k0.f228819a;
            C57569k0.m179955w0(new Runnable() { // from class: hi3.c
                @Override // java.lang.Runnable
                public final void run() {
                    C32186f.m95273g();
                }
            });
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C32186f.class);
        }
    }

    /* renamed from: g */
    public static final void m95273g() {
        if (C72602a.m228783d(C32186f.class)) {
            return;
        }
        try {
            SharedPreferences sharedPreferences = C18749v.m49442l().getSharedPreferences("com.facebook.internal.MODEL_STORE", 0);
            String string = sharedPreferences.getString("models", null);
            JSONObject jSONObject = (string == null || string.length() == 0) ? new JSONObject() : new JSONObject(string);
            long j14 = sharedPreferences.getLong("model_request_timestamp", 0L);
            C57570l c57570l = C57570l.f228827a;
            if (!C57570l.m179982g(C57570l.b.ModelRequest) || jSONObject.length() == 0 || !f121000a.m95282n(j14)) {
                jSONObject = f121000a.m95280k();
                if (jSONObject == null) {
                    return;
                } else {
                    sharedPreferences.edit().putString("models", jSONObject.toString()).putLong("model_request_timestamp", System.currentTimeMillis()).apply();
                }
            }
            C32186f c32186f = f121000a;
            c32186f.m95278e(jSONObject);
            c32186f.m95279h();
        } catch (Exception unused) {
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C32186f.class);
        }
    }

    /* renamed from: i */
    public static final void m95274i() {
        if (C72602a.m228783d(C32186f.class)) {
            return;
        }
        try {
            C40538e.m121767b();
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C32186f.class);
        }
    }

    /* renamed from: j */
    public static final void m95275j() {
        if (C72602a.m228783d(C32186f.class)) {
            return;
        }
        try {
            C27328a.m81245a();
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C32186f.class);
        }
    }

    @JvmStatic
    /* renamed from: l */
    public static final File m95276l(@NotNull a task) {
        if (C72602a.m228783d(C32186f.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(task, "task");
            b bVar = taskHandlers.get(task.m95289i());
            if (bVar == null) {
                return null;
            }
            return bVar.getRuleFile();
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C32186f.class);
            return null;
        }
    }

    @JvmStatic
    /* renamed from: q */
    public static final String[] m95277q(@NotNull a task, @NotNull float[][] denses, @NotNull String[] texts) {
        if (C72602a.m228783d(C32186f.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(task, "task");
            Intrinsics.checkNotNullParameter(denses, "denses");
            Intrinsics.checkNotNullParameter(texts, "texts");
            b bVar = taskHandlers.get(task.m95289i());
            C32182b model = bVar == null ? null : bVar.getModel();
            if (model == null) {
                return null;
            }
            float[] thresholds = bVar.getThresholds();
            int length = texts.length;
            int length2 = denses[0].length;
            C32181a c32181a = new C32181a(new int[]{length, length2});
            if (length > 0) {
                int i14 = 0;
                while (true) {
                    int i15 = i14 + 1;
                    System.arraycopy(denses[i14], 0, c32181a.getData(), i14 * length2, length2);
                    if (i15 >= length) {
                        break;
                    }
                    i14 = i15;
                }
            }
            C32181a c32181aM95265b = model.m95265b(c32181a, texts, task.m95288b());
            if (c32181aM95265b != null && thresholds != null && c32181aM95265b.getData().length != 0 && thresholds.length != 0) {
                int i16 = c.f121017a[task.ordinal()];
                if (i16 == 1) {
                    return f121000a.m95286s(c32181aM95265b, thresholds);
                }
                if (i16 == 2) {
                    return f121000a.m95285r(c32181aM95265b, thresholds);
                }
                throw new NoWhenBranchMatchedException();
            }
            return null;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C32186f.class);
            return null;
        }
    }

    /* renamed from: e */
    public final void m95278e(JSONObject models) {
        if (C72602a.m228783d(this)) {
            return;
        }
        try {
            Iterator<String> itKeys = models.keys();
            while (itKeys.hasNext()) {
                try {
                    b bVarM95305c = b.INSTANCE.m95305c(models.getJSONObject(itKeys.next()));
                    if (bVarM95305c != null) {
                        taskHandlers.put(bVarM95305c.getUseCase(), bVarM95305c);
                    }
                } catch (JSONException unused) {
                    return;
                }
            }
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
        }
    }

    /* renamed from: h */
    public final void m95279h() {
        if (C72602a.m228783d(this)) {
            return;
        }
        try {
            ArrayList arrayList = new ArrayList();
            String assetUri = null;
            int iMax = 0;
            for (Map.Entry<String, b> entry : taskHandlers.entrySet()) {
                String key = entry.getKey();
                b value = entry.getValue();
                if (Intrinsics.m123810e(key, a.MTML_APP_EVENT_PREDICTION.m95289i())) {
                    String assetUri2 = value.getAssetUri();
                    int iMax2 = Math.max(iMax, value.getVersionId());
                    C57570l c57570l = C57570l.f228827a;
                    if (C57570l.m179982g(C57570l.b.SuggestedEvents) && m95281m()) {
                        arrayList.add(value.m95299j(new Runnable() { // from class: hi3.d
                            @Override // java.lang.Runnable
                            public final void run() {
                                C32186f.m95274i();
                            }
                        }));
                    }
                    assetUri = assetUri2;
                    iMax = iMax2;
                }
                if (Intrinsics.m123810e(key, a.MTML_INTEGRITY_DETECT.m95289i())) {
                    assetUri = value.getAssetUri();
                    iMax = Math.max(iMax, value.getVersionId());
                    C57570l c57570l2 = C57570l.f228827a;
                    if (C57570l.m179982g(C57570l.b.IntelligentIntegrity)) {
                        arrayList.add(value.m95299j(new Runnable() { // from class: hi3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                C32186f.m95275j();
                            }
                        }));
                    }
                }
            }
            if (assetUri == null || iMax <= 0 || arrayList.isEmpty()) {
                return;
            }
            b.INSTANCE.m95308f(new b("MTML", assetUri, null, iMax, null), arrayList);
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
        }
    }

    /* renamed from: k */
    public final JSONObject m95280k() {
        if (C72602a.m228783d(this)) {
            return null;
        }
        try {
            Bundle bundle = new Bundle();
            bundle.putString("fields", TextUtils.join(",", new String[]{"use_case", "version_id", "asset_uri", "rules_uri", "thresholds"}));
            GraphRequest graphRequestM48786x = GraphRequest.INSTANCE.m48786x(null, "app/model_asset", null);
            graphRequestM48786x.m48720H(bundle);
            JSONObject graphObject = graphRequestM48786x.m48725k().getGraphObject();
            if (graphObject == null) {
                return null;
            }
            return m95284p(graphObject);
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
            return null;
        }
    }

    /* renamed from: m */
    public final boolean m95281m() {
        if (C72602a.m228783d(this)) {
            return false;
        }
        try {
            Locale localeM179908J = C57569k0.m179908J();
            if (localeM179908J == null) {
                return true;
            }
            String language = localeM179908J.getLanguage();
            Intrinsics.checkNotNullExpressionValue(language, "locale.language");
            return StringsKt.m130301U(language, "en", false, 2, null);
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
            return false;
        }
    }

    /* renamed from: n */
    public final boolean m95282n(long timestamp) {
        if (C72602a.m228783d(this) || timestamp == 0) {
            return false;
        }
        try {
            return System.currentTimeMillis() - timestamp < 259200000;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
            return false;
        }
    }

    /* renamed from: o */
    public final float[] m95283o(JSONArray jsonArray) {
        if (C72602a.m228783d(this) || jsonArray == null) {
            return null;
        }
        try {
            float[] fArr = new float[jsonArray.length()];
            int length = jsonArray.length();
            if (length > 0) {
                int i14 = 0;
                while (true) {
                    int i15 = i14 + 1;
                    try {
                        String string = jsonArray.getString(i14);
                        Intrinsics.checkNotNullExpressionValue(string, "jsonArray.getString(i)");
                        fArr[i14] = Float.parseFloat(string);
                    } catch (JSONException unused) {
                    }
                    if (i15 >= length) {
                        break;
                    }
                    i14 = i15;
                }
            }
            return fArr;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
            return null;
        }
    }

    /* renamed from: p */
    public final JSONObject m95284p(JSONObject jsonObject) {
        if (C72602a.m228783d(this)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            try {
                JSONArray jSONArray = jsonObject.getJSONArray("data");
                int length = jSONArray.length();
                if (length > 0) {
                    int i14 = 0;
                    while (true) {
                        int i15 = i14 + 1;
                        JSONObject jSONObject2 = jSONArray.getJSONObject(i14);
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("version_id", jSONObject2.getString("version_id"));
                        jSONObject3.put("use_case", jSONObject2.getString("use_case"));
                        jSONObject3.put("thresholds", jSONObject2.getJSONArray("thresholds"));
                        jSONObject3.put("asset_uri", jSONObject2.getString("asset_uri"));
                        if (jSONObject2.has("rules_uri")) {
                            jSONObject3.put("rules_uri", jSONObject2.getString("rules_uri"));
                        }
                        jSONObject.put(jSONObject2.getString("use_case"), jSONObject3);
                        if (i15 >= length) {
                            break;
                        }
                        i14 = i15;
                    }
                }
                return jSONObject;
            } catch (JSONException unused) {
                return new JSONObject();
            }
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
            return null;
        }
    }

    /* renamed from: r */
    public final String[] m95285r(C32181a res, float[] thresholds) {
        if (C72602a.m228783d(this)) {
            return null;
        }
        try {
            int iM95259b = res.m95259b(0);
            int iM95259b2 = res.m95259b(1);
            float[] data = res.getData();
            if (iM95259b2 != thresholds.length) {
                return null;
            }
            IntRange intRangeM123966D = C41123b.m123966D(0, iM95259b);
            ArrayList arrayList = new ArrayList(C41064g.m123540y(intRangeM123966D, 10));
            Iterator<Integer> it = intRangeM123966D.iterator();
            while (it.hasNext()) {
                int iNextInt = ((IntIterator) it).nextInt();
                String str = DevicePublicKeyStringDef.NONE;
                int length = thresholds.length;
                int i14 = 0;
                int i15 = 0;
                while (i14 < length) {
                    int i16 = i15 + 1;
                    if (data[(iNextInt * iM95259b2) + i15] >= thresholds[i14]) {
                        str = MTML_INTEGRITY_DETECT_PREDICTION.get(i15);
                    }
                    i14++;
                    i15 = i16;
                }
                arrayList.add(str);
            }
            Object[] array = arrayList.toArray(new String[0]);
            if (array != null) {
                return (String[]) array;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
            return null;
        }
    }

    /* renamed from: s */
    public final String[] m95286s(C32181a res, float[] thresholds) {
        if (C72602a.m228783d(this)) {
            return null;
        }
        try {
            int iM95259b = res.m95259b(0);
            int iM95259b2 = res.m95259b(1);
            float[] data = res.getData();
            if (iM95259b2 != thresholds.length) {
                return null;
            }
            IntRange intRangeM123966D = C41123b.m123966D(0, iM95259b);
            ArrayList arrayList = new ArrayList(C41064g.m123540y(intRangeM123966D, 10));
            Iterator<Integer> it = intRangeM123966D.iterator();
            while (it.hasNext()) {
                int iNextInt = ((IntIterator) it).nextInt();
                String str = "other";
                int length = thresholds.length;
                int i14 = 0;
                int i15 = 0;
                while (i14 < length) {
                    int i16 = i15 + 1;
                    if (data[(iNextInt * iM95259b2) + i15] >= thresholds[i14]) {
                        str = MTML_SUGGESTED_EVENTS_PREDICTION.get(i15);
                    }
                    i14++;
                    i15 = i16;
                }
                arrayList.add(str);
            }
            Object[] array = arrayList.toArray(new String[0]);
            if (array != null) {
                return (String[]) array;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
            return null;
        }
    }
}
