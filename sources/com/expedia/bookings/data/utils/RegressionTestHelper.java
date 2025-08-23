package com.expedia.bookings.data.utils;

import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: RegressionTestHelper.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0006\u0010\u0003\u001a\u0004\b\u0004\u0010\u0007\"\u0004\b\b\u0010\tR&\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\f\u0010\u0003\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R4\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\u0012j\b\u0012\u0004\u0012\u00020\u000b`\u00138\u0006@\u0006X\u0087.¢\u0006\u0014\n\u0000\u0012\u0004\b\u0014\u0010\u0003\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/bookings/data/utils/RegressionTestHelper;", "", "<init>", "()V", "isNearbyTest", "", "isNearbyTest$annotations", "()Z", "setNearbyTest", "(Z)V", "currentInstrumentationTestDirectory", "", "getCurrentInstrumentationTestDirectory$annotations", "getCurrentInstrumentationTestDirectory", "()Ljava/lang/String;", "setCurrentInstrumentationTestDirectory", "(Ljava/lang/String;)V", "recordedResponseJsonList", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "getRecordedResponseJsonList$annotations", "getRecordedResponseJsonList", "()Ljava/util/ArrayList;", "setRecordedResponseJsonList", "(Ljava/util/ArrayList;)V", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class RegressionTestHelper {
    private static String currentInstrumentationTestDirectory;
    private static boolean isNearbyTest;
    public static ArrayList<String> recordedResponseJsonList;

    @NotNull
    public static final RegressionTestHelper INSTANCE = new RegressionTestHelper();
    public static final int $stable = 8;

    private RegressionTestHelper() {
    }

    public static final String getCurrentInstrumentationTestDirectory() {
        return currentInstrumentationTestDirectory;
    }

    @NotNull
    public static final ArrayList<String> getRecordedResponseJsonList() {
        ArrayList<String> arrayList = recordedResponseJsonList;
        if (arrayList != null) {
            return arrayList;
        }
        Intrinsics.m123828w("recordedResponseJsonList");
        return null;
    }

    public static final boolean isNearbyTest() {
        return isNearbyTest;
    }

    public static final void setCurrentInstrumentationTestDirectory(String str) {
        currentInstrumentationTestDirectory = str;
    }

    public static final void setNearbyTest(boolean z14) {
        isNearbyTest = z14;
    }

    public static final void setRecordedResponseJsonList(@NotNull ArrayList<String> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        recordedResponseJsonList = arrayList;
    }

    @JvmStatic
    public static /* synthetic */ void getCurrentInstrumentationTestDirectory$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getRecordedResponseJsonList$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void isNearbyTest$annotations() {
    }
}
