package com.expedia.bookings.activity;

import com.expedia.bookings.loyalty.onboarding.universalonboarding.UniversalOnboardingActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: NonInteractiveActivity.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/activity/NonInteractiveActivity;", "", "activityName", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getActivityName", "()Ljava/lang/String;", "SPLASH_SCREEN", "SPLASH_SCREEN_ALIAS", "DEEP_LINK_ROUTER", "ONBOARDING_ROUTER", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class NonInteractiveActivity {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ NonInteractiveActivity[] $VALUES;
    public static final NonInteractiveActivity DEEP_LINK_ROUTER;
    public static final NonInteractiveActivity ONBOARDING_ROUTER;
    public static final NonInteractiveActivity SPLASH_SCREEN;
    public static final NonInteractiveActivity SPLASH_SCREEN_ALIAS;

    @NotNull
    private final String activityName;

    private static final /* synthetic */ NonInteractiveActivity[] $values() {
        return new NonInteractiveActivity[]{SPLASH_SCREEN, SPLASH_SCREEN_ALIAS, DEEP_LINK_ROUTER, ONBOARDING_ROUTER};
    }

    static {
        String name = RouterActivity.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        SPLASH_SCREEN = new NonInteractiveActivity("SPLASH_SCREEN", 0, name);
        SPLASH_SCREEN_ALIAS = new NonInteractiveActivity("SPLASH_SCREEN_ALIAS", 1, "com.expedia.bookings.activity.SearchActivity");
        String name2 = DeepLinkRouterActivity.class.getName();
        Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
        DEEP_LINK_ROUTER = new NonInteractiveActivity("DEEP_LINK_ROUTER", 2, name2);
        String name3 = UniversalOnboardingActivity.class.getName();
        Intrinsics.checkNotNullExpressionValue(name3, "getName(...)");
        ONBOARDING_ROUTER = new NonInteractiveActivity("ONBOARDING_ROUTER", 3, name3);
        NonInteractiveActivity[] nonInteractiveActivityArr$values = $values();
        $VALUES = nonInteractiveActivityArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(nonInteractiveActivityArr$values);
    }

    private NonInteractiveActivity(String str, int i14, String str2) {
        this.activityName = str2;
    }

    @NotNull
    public static EnumEntries<NonInteractiveActivity> getEntries() {
        return $ENTRIES;
    }

    public static NonInteractiveActivity valueOf(String str) {
        return (NonInteractiveActivity) Enum.valueOf(NonInteractiveActivity.class, str);
    }

    public static NonInteractiveActivity[] values() {
        return (NonInteractiveActivity[]) $VALUES.clone();
    }

    @NotNull
    public final String getActivityName() {
        return this.activityName;
    }
}
