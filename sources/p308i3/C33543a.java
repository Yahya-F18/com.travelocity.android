package p308i3;

import android.os.Build;
import android.os.ext.SdkExtensions;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BuildCompat.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\n\u0010\rR\u0014\u0010\u0010\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\rR\u0014\u0010\u0012\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\rR\u0014\u0010\u0014\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\r¨\u0006\u0015"}, m122960d2 = {"Li3/a;", "", "<init>", "()V", "", "codename", "buildCodename", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ljava/lang/String;)Z", "b", "()Z", "", "I", "R_EXTENSION_INT", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "S_EXTENSION_INT", "d", "T_EXTENSION_INT", "e", "AD_SERVICES_EXTENSION_INT", "core_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: i3.a */
/* loaded from: classes.dex */
public final class C33543a {

    /* renamed from: a */
    @NotNull
    public static final C33543a f126713a = new C33543a();

    /* renamed from: b, reason: from kotlin metadata */
    @JvmField
    public static final int R_EXTENSION_INT;

    /* renamed from: c, reason: from kotlin metadata */
    @JvmField
    public static final int S_EXTENSION_INT;

    /* renamed from: d, reason: from kotlin metadata */
    @JvmField
    public static final int T_EXTENSION_INT;

    /* renamed from: e, reason: from kotlin metadata */
    @JvmField
    public static final int AD_SERVICES_EXTENSION_INT;

    /* compiled from: BuildCompat.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Li3/a$a;", "", "<init>", "()V", "", "extension", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)I", "core_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: i3.a$a */
    public static final class a {

        /* renamed from: a */
        @NotNull
        public static final a f126718a = new a();

        private a() {
        }

        /* renamed from: a */
        public final int m99644a(int extension) {
            return SdkExtensions.getExtensionVersion(extension);
        }
    }

    static {
        int i14 = Build.VERSION.SDK_INT;
        R_EXTENSION_INT = i14 >= 30 ? a.f126718a.m99644a(30) : 0;
        S_EXTENSION_INT = i14 >= 30 ? a.f126718a.m99644a(31) : 0;
        T_EXTENSION_INT = i14 >= 30 ? a.f126718a.m99644a(33) : 0;
        AD_SERVICES_EXTENSION_INT = i14 >= 30 ? a.f126718a.m99644a(1000000) : 0;
    }

    private C33543a() {
    }

    @JvmStatic
    /* renamed from: a */
    public static final boolean m99642a(@NotNull String codename, @NotNull String buildCodename) {
        Intrinsics.checkNotNullParameter(codename, "codename");
        Intrinsics.checkNotNullParameter(buildCodename, "buildCodename");
        if (Intrinsics.m123810e("REL", buildCodename)) {
            return false;
        }
        Locale locale = Locale.ROOT;
        String upperCase = buildCodename.toUpperCase(locale);
        Intrinsics.checkNotNullExpressionValue(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
        String upperCase2 = codename.toUpperCase(locale);
        Intrinsics.checkNotNullExpressionValue(upperCase2, "this as java.lang.String).toUpperCase(Locale.ROOT)");
        return upperCase.compareTo(upperCase2) >= 0;
    }

    @JvmStatic
    /* renamed from: b */
    public static final boolean m99643b() {
        if (Build.VERSION.SDK_INT < 34) {
            return false;
        }
        String CODENAME = Build.VERSION.CODENAME;
        Intrinsics.checkNotNullExpressionValue(CODENAME, "CODENAME");
        return m99642a("VanillaIceCream", CODENAME);
    }
}
