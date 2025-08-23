package com.expedia.bookings.androidcommon.util;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;
import vq1.ScreenBorderRatio;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ScreenSizeBorderRatioByPage.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\bj\u0002\b\t¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/util/ScreenSizeBorderRatioByPage;", "", "Lvq1/u;", "borderRatio", "<init>", "(Ljava/lang/String;ILvq1/u;)V", "getValue", "()Lvq1/u;", "Lvq1/u;", "HOME", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class ScreenSizeBorderRatioByPage {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ScreenSizeBorderRatioByPage[] $VALUES;
    public static final ScreenSizeBorderRatioByPage HOME = new ScreenSizeBorderRatioByPage("HOME", 0, new ScreenBorderRatio(0.05f, 0.0f, 0.06666667f, 0.016666668f));

    @NotNull
    private final ScreenBorderRatio borderRatio;

    private static final /* synthetic */ ScreenSizeBorderRatioByPage[] $values() {
        return new ScreenSizeBorderRatioByPage[]{HOME};
    }

    static {
        ScreenSizeBorderRatioByPage[] screenSizeBorderRatioByPageArr$values = $values();
        $VALUES = screenSizeBorderRatioByPageArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(screenSizeBorderRatioByPageArr$values);
    }

    private ScreenSizeBorderRatioByPage(String str, int i14, ScreenBorderRatio screenBorderRatio) {
        this.borderRatio = screenBorderRatio;
    }

    @NotNull
    public static EnumEntries<ScreenSizeBorderRatioByPage> getEntries() {
        return $ENTRIES;
    }

    public static ScreenSizeBorderRatioByPage valueOf(String str) {
        return (ScreenSizeBorderRatioByPage) Enum.valueOf(ScreenSizeBorderRatioByPage.class, str);
    }

    public static ScreenSizeBorderRatioByPage[] values() {
        return (ScreenSizeBorderRatioByPage[]) $VALUES.clone();
    }

    @NotNull
    /* renamed from: getValue, reason: from getter */
    public final ScreenBorderRatio getBorderRatio() {
        return this.borderRatio;
    }
}
