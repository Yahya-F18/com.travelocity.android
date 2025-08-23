package kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization;

import java.util.Arrays;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.BinaryVersion;
import org.jetbrains.annotations.NotNull;

/* compiled from: JvmMetadataVersion.kt */
/* loaded from: classes11.dex */
public final class JvmMetadataVersion extends BinaryVersion {

    /* renamed from: h */
    @NotNull
    public static final Companion f162828h = new Companion(null);

    /* renamed from: i */
    @JvmField
    @NotNull
    public static final JvmMetadataVersion f162829i;

    /* renamed from: j */
    @JvmField
    @NotNull
    public static final JvmMetadataVersion f162830j;

    /* renamed from: k */
    @JvmField
    @NotNull
    public static final JvmMetadataVersion f162831k;

    /* renamed from: g */
    public final boolean f162832g;

    /* compiled from: JvmMetadataVersion.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    static {
        JvmMetadataVersion jvmMetadataVersion = new JvmMetadataVersion(2, 0, 0);
        f162829i = jvmMetadataVersion;
        f162830j = jvmMetadataVersion.m127821m();
        f162831k = new JvmMetadataVersion(new int[0]);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JvmMetadataVersion(@NotNull int[] versionArray, boolean z14) {
        super(Arrays.copyOf(versionArray, versionArray.length));
        Intrinsics.checkNotNullParameter(versionArray, "versionArray");
        this.f162832g = z14;
    }

    /* renamed from: h */
    public final boolean m127816h(@NotNull JvmMetadataVersion metadataVersionFromLanguageVersion) {
        Intrinsics.checkNotNullParameter(metadataVersionFromLanguageVersion, "metadataVersionFromLanguageVersion");
        if (m127588a() == 2 && m127589b() == 0) {
            JvmMetadataVersion jvmMetadataVersion = f162829i;
            if (jvmMetadataVersion.m127588a() == 1 && jvmMetadataVersion.m127589b() == 8) {
                return true;
            }
        }
        return m127817i(metadataVersionFromLanguageVersion.m127819k(this.f162832g));
    }

    /* renamed from: i */
    public final boolean m127817i(JvmMetadataVersion jvmMetadataVersion) {
        if ((m127588a() == 1 && m127589b() == 0) || m127588a() == 0) {
            return false;
        }
        return !m127820l(jvmMetadataVersion);
    }

    /* renamed from: j */
    public final boolean m127818j() {
        return this.f162832g;
    }

    @NotNull
    /* renamed from: k */
    public final JvmMetadataVersion m127819k(boolean z14) {
        JvmMetadataVersion jvmMetadataVersion = z14 ? f162829i : f162830j;
        return jvmMetadataVersion.m127820l(this) ? jvmMetadataVersion : this;
    }

    /* renamed from: l */
    public final boolean m127820l(JvmMetadataVersion jvmMetadataVersion) {
        if (m127588a() > jvmMetadataVersion.m127588a()) {
            return true;
        }
        return m127588a() >= jvmMetadataVersion.m127588a() && m127589b() > jvmMetadataVersion.m127589b();
    }

    @NotNull
    /* renamed from: m */
    public final JvmMetadataVersion m127821m() {
        return (m127588a() == 1 && m127589b() == 9) ? new JvmMetadataVersion(2, 0, 0) : new JvmMetadataVersion(m127588a(), m127589b() + 1, 0);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public JvmMetadataVersion(@NotNull int... numbers) {
        this(numbers, false);
        Intrinsics.checkNotNullParameter(numbers, "numbers");
    }
}
