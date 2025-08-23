package ox2;

import android.content.Context;
import android.content.SharedPreferences;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: VacSharedUtil.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m122960d2 = {"Lox2/b;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ox2.b */
/* loaded from: classes2.dex */
public final class C58507b {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* compiled from: VacSharedUtil.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\u000fJ%\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J%\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0006¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lox2/b$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", Element.JSON_PROPERTY_KEY, "", "defaultValue", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/content/Context;Ljava/lang/String;I)I", "value", "", "d", "(Landroid/content/Context;Ljava/lang/String;I)V", "", "b", "(Landroid/content/Context;Ljava/lang/String;Z)Z", "e", "(Landroid/content/Context;Ljava/lang/String;Z)V", "appContext", "conversationType", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroid/content/Context;Ljava/lang/String;)V", "DEFAULT_VALUE_SET", "Ljava/lang/String;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ox2.b$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final int m182873a(@NotNull Context context, @NotNull String key, int defaultValue) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(key, "key");
            return context.getSharedPreferences("vac_shared_pref", 0).getInt(key, defaultValue);
        }

        /* renamed from: b */
        public final boolean m182874b(@NotNull Context context, @NotNull String key, boolean defaultValue) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(key, "key");
            return context.getSharedPreferences("vac_shared_pref", 0).getBoolean(key, defaultValue);
        }

        /* renamed from: c */
        public final void m182875c(@NotNull Context appContext, @NotNull String conversationType) {
            Intrinsics.checkNotNullParameter(appContext, "appContext");
            Intrinsics.checkNotNullParameter(conversationType, "conversationType");
            SharedPreferences sharedPreferences = appContext.getSharedPreferences("vac_shared_pref", 0);
            if (sharedPreferences.getBoolean("default_value_set", false)) {
                return;
            }
            m182877e(appContext, C58506a.f232682a.m182871b(conversationType), false);
            sharedPreferences.edit().putBoolean("default_value_set", true).apply();
        }

        /* renamed from: d */
        public final void m182876d(@NotNull Context context, @NotNull String key, int value) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(key, "key");
            SharedPreferences.Editor editorEdit = context.getSharedPreferences("vac_shared_pref", 0).edit();
            editorEdit.putInt(key, value);
            editorEdit.apply();
        }

        /* renamed from: e */
        public final void m182877e(@NotNull Context context, @NotNull String key, boolean value) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(key, "key");
            SharedPreferences.Editor editorEdit = context.getSharedPreferences("vac_shared_pref", 0).edit();
            editorEdit.putBoolean(key, value);
            editorEdit.apply();
        }

        public Companion() {
        }
    }
}
