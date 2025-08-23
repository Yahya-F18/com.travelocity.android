package com.expedia.bookings.appstartup;

import com.expedia.bookings.androidcommon.performance.ComponentId;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: AppStartupComponentId.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0003\u001a\u00020\u0004H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/appstartup/AppStartupComponentId;", "Lcom/expedia/bookings/androidcommon/performance/ComponentId;", "", "id", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "SPLASH_SCREEN", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class AppStartupComponentId implements ComponentId {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AppStartupComponentId[] $VALUES;
    public static final AppStartupComponentId SPLASH_SCREEN = new AppStartupComponentId("SPLASH_SCREEN", 0, "splash_screen");

    @NotNull
    private final String id;

    private static final /* synthetic */ AppStartupComponentId[] $values() {
        return new AppStartupComponentId[]{SPLASH_SCREEN};
    }

    static {
        AppStartupComponentId[] appStartupComponentIdArr$values = $values();
        $VALUES = appStartupComponentIdArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(appStartupComponentIdArr$values);
    }

    private AppStartupComponentId(String str, int i14, String str2) {
        this.id = str2;
    }

    @NotNull
    public static EnumEntries<AppStartupComponentId> getEntries() {
        return $ENTRIES;
    }

    public static AppStartupComponentId valueOf(String str) {
        return (AppStartupComponentId) Enum.valueOf(AppStartupComponentId.class, str);
    }

    public static AppStartupComponentId[] values() {
        return (AppStartupComponentId[]) $VALUES.clone();
    }

    @Override // com.expedia.bookings.androidcommon.performance.ComponentId
    @NotNull
    /* renamed from: id, reason: from getter */
    public String getId() {
        return this.id;
    }
}
