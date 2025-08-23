package iy2;

import android.content.Context;
import android.content.SharedPreferences;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: RomiePreferenceUtil.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m122960d2 = {"Liy2/e;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: iy2.e */
/* loaded from: classes2.dex */
public final class C35796e {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* compiled from: RomiePreferenceUtil.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\r\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u000f¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Liy2/e$a;", "", "<init>", "()V", "Landroid/content/Context;", "appContext", "", Element.JSON_PROPERTY_KEY, "", "isDismissed", "", "d", "(Landroid/content/Context;Ljava/lang/String;Z)V", "b", "(Landroid/content/Context;Ljava/lang/String;)Z", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/content/Context;)J", "currentTimestamp", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroid/content/Context;J)V", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: iy2.e$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final long m107051a(@NotNull Context appContext) {
            Intrinsics.checkNotNullParameter(appContext, "appContext");
            return appContext.getSharedPreferences("romie_shared_pref", 0).getLong("romie_survey_exit_expiration_time", -1L);
        }

        /* renamed from: b */
        public final boolean m107052b(@NotNull Context appContext, @NotNull String key) {
            Intrinsics.checkNotNullParameter(appContext, "appContext");
            Intrinsics.checkNotNullParameter(key, "key");
            return appContext.getSharedPreferences("romie_shared_pref", 0).getBoolean(key, false);
        }

        /* renamed from: c */
        public final void m107053c(@NotNull Context appContext, long currentTimestamp) {
            Intrinsics.checkNotNullParameter(appContext, "appContext");
            SharedPreferences.Editor editorEdit = appContext.getSharedPreferences("romie_shared_pref", 0).edit();
            editorEdit.putLong("romie_survey_exit_expiration_time", currentTimestamp);
            editorEdit.apply();
        }

        /* renamed from: d */
        public final void m107054d(@NotNull Context appContext, @NotNull String key, boolean isDismissed) {
            Intrinsics.checkNotNullParameter(appContext, "appContext");
            Intrinsics.checkNotNullParameter(key, "key");
            SharedPreferences.Editor editorEdit = appContext.getSharedPreferences("romie_shared_pref", 0).edit();
            editorEdit.putBoolean(key, isDismissed);
            editorEdit.apply();
        }

        public Companion() {
        }
    }
}
