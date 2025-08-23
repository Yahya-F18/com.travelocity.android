package hi3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import hi3.C32186f;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41077t;
import kotlin.collections.C41081x;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ti3.C72602a;

/* compiled from: Model.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u001a\n\u0002\u0010%\n\u0002\b\u0005\b\u0007\u0018\u0000 (2\u00020\u0001:\u0001\u000eB\u001d\b\u0002\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007J-\u0010\f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\u00042\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\t2\u0006\u0010\u000b\u001a\u00020\u0003¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u000fR\u0014\u0010\u0015\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u000fR\u0014\u0010\u0017\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u000fR\u0014\u0010\u0019\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u000fR\u0014\u0010\u001b\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u000fR\u0014\u0010\u001d\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u000fR\u0014\u0010\u001f\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u000fR\u0014\u0010!\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u000fR\u0014\u0010#\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010\u000fR \u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006)"}, m122960d2 = {"Lhi3/b;", "", "", "", "Lhi3/a;", "weights", "<init>", "(Ljava/util/Map;)V", "dense", "", "texts", "task", "b", "(Lhi3/a;[Ljava/lang/String;Ljava/lang/String;)Lhi3/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lhi3/a;", "embedding", "convs0Weight", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "convs1Weight", "d", "convs2Weight", "e", "convs0Bias", PhoneLaunchActivity.TAG, "convs1Bias", "g", "convs2Bias", "h", "fc1Weight", "i", "fc2Weight", "j", "fc1Bias", "k", "fc2Bias", "", "l", "Ljava/util/Map;", "finalWeights", "m", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: hi3.b */
/* loaded from: classes7.dex */
public final class C32182b {

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: n */
    @NotNull
    public static final Map<String, String> f120987n = C41077t.m123592l(TuplesKt.m122991a("embedding.weight", "embed.weight"), TuplesKt.m122991a("dense1.weight", "fc1.weight"), TuplesKt.m122991a("dense2.weight", "fc2.weight"), TuplesKt.m122991a("dense3.weight", "fc3.weight"), TuplesKt.m122991a("dense1.bias", "fc1.bias"), TuplesKt.m122991a("dense2.bias", "fc2.bias"), TuplesKt.m122991a("dense3.bias", "fc3.bias"));

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C32181a embedding;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C32181a convs0Weight;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C32181a convs1Weight;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C32181a convs2Weight;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final C32181a convs0Bias;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final C32181a convs1Bias;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final C32181a convs2Bias;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final C32181a fc1Weight;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final C32181a fc2Weight;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final C32181a fc1Bias;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final C32181a fc2Bias;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final Map<String, C32181a> finalWeights;

    /* compiled from: Model.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R \u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lhi3/b$a;", "", "<init>", "()V", "Ljava/io/File;", "file", "Lhi3/b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/io/File;)Lhi3/b;", "", "", "Lhi3/a;", "b", "(Ljava/io/File;)Ljava/util/Map;", "", "SEQ_LEN", "I", "mapping", "Ljava/util/Map;", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: hi3.b$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final C32182b m95266a(@NotNull File file) {
            Intrinsics.checkNotNullParameter(file, "file");
            Map<String, C32181a> mapM95267b = m95267b(file);
            DefaultConstructorMarker defaultConstructorMarker = null;
            if (mapM95267b == null) {
                return null;
            }
            try {
                return new C32182b(mapM95267b, defaultConstructorMarker);
            } catch (Exception unused) {
                return null;
            }
        }

        /* renamed from: b */
        public final Map<String, C32181a> m95267b(File file) {
            Map<String, C32181a> mapM95322c = C32190j.m95322c(file);
            if (mapM95322c == null) {
                return null;
            }
            HashMap map = new HashMap();
            Map mapM95264a = C32182b.m95264a();
            for (Map.Entry<String, C32181a> entry : mapM95322c.entrySet()) {
                String key = entry.getKey();
                if (mapM95264a.containsKey(entry.getKey()) && (key = (String) mapM95264a.get(entry.getKey())) == null) {
                    return null;
                }
                map.put(key, entry.getValue());
            }
            return map;
        }

        public Companion() {
        }
    }

    public /* synthetic */ C32182b(Map map, DefaultConstructorMarker defaultConstructorMarker) {
        this(map);
    }

    /* renamed from: a */
    public static final /* synthetic */ Map m95264a() {
        if (C72602a.m228783d(C32182b.class)) {
            return null;
        }
        try {
            return f120987n;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C32182b.class);
            return null;
        }
    }

    /* renamed from: b */
    public final C32181a m95265b(@NotNull C32181a dense, @NotNull String[] texts, @NotNull String task) {
        if (C72602a.m228783d(this)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(dense, "dense");
            Intrinsics.checkNotNullParameter(texts, "texts");
            Intrinsics.checkNotNullParameter(task, "task");
            C32189i c32189i = C32189i.f121021a;
            C32181a c32181aM95311c = C32189i.m95311c(C32189i.m95313e(texts, 128, this.embedding), this.convs0Weight);
            C32189i.m95309a(c32181aM95311c, this.convs0Bias);
            C32189i.m95317i(c32181aM95311c);
            C32181a c32181aM95311c2 = C32189i.m95311c(c32181aM95311c, this.convs1Weight);
            C32189i.m95309a(c32181aM95311c2, this.convs1Bias);
            C32189i.m95317i(c32181aM95311c2);
            C32181a c32181aM95315g = C32189i.m95315g(c32181aM95311c2, 2);
            C32181a c32181aM95311c3 = C32189i.m95311c(c32181aM95315g, this.convs2Weight);
            C32189i.m95309a(c32181aM95311c3, this.convs2Bias);
            C32189i.m95317i(c32181aM95311c3);
            C32181a c32181aM95315g2 = C32189i.m95315g(c32181aM95311c, c32181aM95311c.m95259b(1));
            C32181a c32181aM95315g3 = C32189i.m95315g(c32181aM95315g, c32181aM95315g.m95259b(1));
            C32181a c32181aM95315g4 = C32189i.m95315g(c32181aM95311c3, c32181aM95311c3.m95259b(1));
            C32189i.m95314f(c32181aM95315g2, 1);
            C32189i.m95314f(c32181aM95315g3, 1);
            C32189i.m95314f(c32181aM95315g4, 1);
            C32181a c32181aM95312d = C32189i.m95312d(C32189i.m95310b(new C32181a[]{c32181aM95315g2, c32181aM95315g3, c32181aM95315g4, dense}), this.fc1Weight, this.fc1Bias);
            C32189i.m95317i(c32181aM95312d);
            C32181a c32181aM95312d2 = C32189i.m95312d(c32181aM95312d, this.fc2Weight, this.fc2Bias);
            C32189i.m95317i(c32181aM95312d2);
            C32181a c32181a = this.finalWeights.get(Intrinsics.m123821p(task, ".weight"));
            C32181a c32181a2 = this.finalWeights.get(Intrinsics.m123821p(task, ".bias"));
            if (c32181a != null && c32181a2 != null) {
                C32181a c32181aM95312d3 = C32189i.m95312d(c32181aM95312d2, c32181a, c32181a2);
                C32189i.m95318j(c32181aM95312d3);
                return c32181aM95312d3;
            }
            return null;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
            return null;
        }
    }

    public C32182b(Map<String, C32181a> map) {
        C32181a c32181a = map.get("embed.weight");
        if (c32181a == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.embedding = c32181a;
        C32189i c32189i = C32189i.f121021a;
        C32181a c32181a2 = map.get("convs.0.weight");
        if (c32181a2 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.convs0Weight = C32189i.m95320l(c32181a2);
        C32181a c32181a3 = map.get("convs.1.weight");
        if (c32181a3 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.convs1Weight = C32189i.m95320l(c32181a3);
        C32181a c32181a4 = map.get("convs.2.weight");
        if (c32181a4 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.convs2Weight = C32189i.m95320l(c32181a4);
        C32181a c32181a5 = map.get("convs.0.bias");
        if (c32181a5 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.convs0Bias = c32181a5;
        C32181a c32181a6 = map.get("convs.1.bias");
        if (c32181a6 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.convs1Bias = c32181a6;
        C32181a c32181a7 = map.get("convs.2.bias");
        if (c32181a7 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.convs2Bias = c32181a7;
        C32181a c32181a8 = map.get("fc1.weight");
        if (c32181a8 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.fc1Weight = C32189i.m95319k(c32181a8);
        C32181a c32181a9 = map.get("fc2.weight");
        if (c32181a9 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.fc2Weight = C32189i.m95319k(c32181a9);
        C32181a c32181a10 = map.get("fc1.bias");
        if (c32181a10 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.fc1Bias = c32181a10;
        C32181a c32181a11 = map.get("fc2.bias");
        if (c32181a11 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.fc2Bias = c32181a11;
        this.finalWeights = new HashMap();
        for (String str : C41081x.m123634j(C32186f.a.MTML_INTEGRITY_DETECT.m95288b(), C32186f.a.MTML_APP_EVENT_PREDICTION.m95288b())) {
            String strM123821p = Intrinsics.m123821p(str, ".weight");
            String strM123821p2 = Intrinsics.m123821p(str, ".bias");
            C32181a c32181a12 = map.get(strM123821p);
            C32181a c32181a13 = map.get(strM123821p2);
            if (c32181a12 != null) {
                this.finalWeights.put(strM123821p, C32189i.m95319k(c32181a12));
            }
            if (c32181a13 != null) {
                this.finalWeights.put(strM123821p2, c32181a13);
            }
        }
    }
}
