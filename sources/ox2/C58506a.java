package ox2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: VacSharedKeys.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\u0007R\u001a\u0010\f\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, m122960d2 = {"Lox2/a;", "", "<init>", "()V", "", "conversationType", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Ljava/lang/String;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/lang/String;", "PERMISSION_PREFS_KEY", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ox2.a */
/* loaded from: classes2.dex */
public final class C58506a {

    /* renamed from: a */
    @NotNull
    public static final C58506a f232682a = new C58506a();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final String PERMISSION_PREFS_KEY = "has_Requested_Permission";

    @NotNull
    /* renamed from: a */
    public final String m182870a(@NotNull String conversationType) {
        Intrinsics.checkNotNullParameter(conversationType, "conversationType");
        return "vac_" + conversationType + "coach_bexai_mark_count";
    }

    @NotNull
    /* renamed from: b */
    public final String m182871b(@NotNull String conversationType) {
        Intrinsics.checkNotNullParameter(conversationType, "conversationType");
        return "mute_unmute_messages_" + conversationType;
    }

    @NotNull
    /* renamed from: c */
    public final String m182872c() {
        return PERMISSION_PREFS_KEY;
    }
}
