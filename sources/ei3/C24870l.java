package ei3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.lang.reflect.Method;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ti3.C72602a;

/* compiled from: InAppPurchaseSkuDetailsWrapper.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\r\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0001\u0012B?\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002\u0012\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bJ+\u0010\u0010\u001a\u0004\u0018\u00010\u00012\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0010\u0010\u000f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0013R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0007\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0018R\u0014\u0010\b\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0018R\u0014\u0010\t\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0018¨\u0006\u001b"}, m122960d2 = {"Lei3/l;", "", "Ljava/lang/Class;", "skuDetailsParamsClazz", "builderClazz", "Ljava/lang/reflect/Method;", "newBuilderMethod", "setTypeMethod", "setSkusListMethod", "buildMethod", "<init>", "(Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;)V", "", "skuType", "", "skuIDs", "d", "(Ljava/lang/String;Ljava/util/List;)Ljava/lang/Object;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/Class;", "e", "()Ljava/lang/Class;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/reflect/Method;", PhoneLaunchActivity.TAG, "g", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: ei3.l */
/* loaded from: classes7.dex */
public final class C24870l {

    /* renamed from: h */
    public static C24870l f89183h;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Class<?> skuDetailsParamsClazz;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Class<?> builderClazz;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Method newBuilderMethod;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Method setTypeMethod;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Method setSkusListMethod;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final Method buildMethod;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: i */
    @NotNull
    public static final AtomicBoolean f89184i = new AtomicBoolean(false);

    /* compiled from: InAppPurchaseSkuDetailsWrapper.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\u0003R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\u000bR\u0014\u0010\r\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000bR\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lei3/l$a;", "", "<init>", "()V", "Lei3/l;", "b", "()Lei3/l;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "", "CLASSNAME_SKU_DETAILS_PARAMS", "Ljava/lang/String;", "CLASSNAME_SKU_DETAILS_PARAMS_BUILDER", "METHOD_BUILD", "METHOD_NEW_BUILDER", "METHOD_SET_SKU_LIST", "METHOD_SET_TYPE", "Ljava/util/concurrent/atomic/AtomicBoolean;", "initialized", "Ljava/util/concurrent/atomic/AtomicBoolean;", "instance", "Lei3/l;", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: ei3.l$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final void m73810a() {
            Class<?> clsM73812a = C24871m.m73812a("com.android.billingclient.api.SkuDetailsParams");
            Class<?> clsM73812a2 = C24871m.m73812a("com.android.billingclient.api.SkuDetailsParams$Builder");
            if (clsM73812a == null || clsM73812a2 == null) {
                return;
            }
            Method methodM73815d = C24871m.m73815d(clsM73812a, "newBuilder", new Class[0]);
            Method methodM73815d2 = C24871m.m73815d(clsM73812a2, "setType", String.class);
            Method methodM73815d3 = C24871m.m73815d(clsM73812a2, "setSkusList", List.class);
            Method methodM73815d4 = C24871m.m73815d(clsM73812a2, "build", new Class[0]);
            if (methodM73815d == null || methodM73815d2 == null || methodM73815d3 == null || methodM73815d4 == null) {
                return;
            }
            C24870l.m73807c(new C24870l(clsM73812a, clsM73812a2, methodM73815d, methodM73815d2, methodM73815d3, methodM73815d4));
        }

        @JvmStatic
        /* renamed from: b */
        public final C24870l m73811b() {
            if (C24870l.m73805a().get()) {
                return C24870l.m73806b();
            }
            m73810a();
            C24870l.m73805a().set(true);
            return C24870l.m73806b();
        }

        public Companion() {
        }
    }

    public C24870l(@NotNull Class<?> skuDetailsParamsClazz, @NotNull Class<?> builderClazz, @NotNull Method newBuilderMethod, @NotNull Method setTypeMethod, @NotNull Method setSkusListMethod, @NotNull Method buildMethod) {
        Intrinsics.checkNotNullParameter(skuDetailsParamsClazz, "skuDetailsParamsClazz");
        Intrinsics.checkNotNullParameter(builderClazz, "builderClazz");
        Intrinsics.checkNotNullParameter(newBuilderMethod, "newBuilderMethod");
        Intrinsics.checkNotNullParameter(setTypeMethod, "setTypeMethod");
        Intrinsics.checkNotNullParameter(setSkusListMethod, "setSkusListMethod");
        Intrinsics.checkNotNullParameter(buildMethod, "buildMethod");
        this.skuDetailsParamsClazz = skuDetailsParamsClazz;
        this.builderClazz = builderClazz;
        this.newBuilderMethod = newBuilderMethod;
        this.setTypeMethod = setTypeMethod;
        this.setSkusListMethod = setSkusListMethod;
        this.buildMethod = buildMethod;
    }

    /* renamed from: a */
    public static final /* synthetic */ AtomicBoolean m73805a() {
        if (C72602a.m228783d(C24870l.class)) {
            return null;
        }
        try {
            return f89184i;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C24870l.class);
            return null;
        }
    }

    /* renamed from: b */
    public static final /* synthetic */ C24870l m73806b() {
        if (C72602a.m228783d(C24870l.class)) {
            return null;
        }
        try {
            return f89183h;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C24870l.class);
            return null;
        }
    }

    /* renamed from: c */
    public static final /* synthetic */ void m73807c(C24870l c24870l) {
        if (C72602a.m228783d(C24870l.class)) {
            return;
        }
        try {
            f89183h = c24870l;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C24870l.class);
        }
    }

    /* renamed from: d */
    public final Object m73808d(String skuType, List<String> skuIDs) {
        Object objM73816e;
        Object objM73816e2;
        if (C72602a.m228783d(this)) {
            return null;
        }
        try {
            C24871m c24871m = C24871m.f89191a;
            Object objM73816e3 = C24871m.m73816e(this.skuDetailsParamsClazz, this.newBuilderMethod, null, new Object[0]);
            if (objM73816e3 == null || (objM73816e = C24871m.m73816e(this.builderClazz, this.setTypeMethod, objM73816e3, skuType)) == null || (objM73816e2 = C24871m.m73816e(this.builderClazz, this.setSkusListMethod, objM73816e, skuIDs)) == null) {
                return null;
            }
            return C24871m.m73816e(this.builderClazz, this.buildMethod, objM73816e2, new Object[0]);
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
            return null;
        }
    }

    @NotNull
    /* renamed from: e */
    public final Class<?> m73809e() {
        if (C72602a.m228783d(this)) {
            return null;
        }
        try {
            return this.skuDetailsParamsClazz;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
            return null;
        }
    }
}
