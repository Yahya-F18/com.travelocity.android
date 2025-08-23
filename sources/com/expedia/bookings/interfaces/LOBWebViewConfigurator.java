package com.expedia.bookings.interfaces;

import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LOBWebViewConfigurator.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u000f\u0010\t\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0002\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/interfaces/LOBWebViewConfigurator;", "", "trackAppWebViewClose", "", "trackAppWebViewBack", "toolbarShouldHavBackButton", "", "context", "Landroid/content/Context;", "overrideToolbarBackNavContentDescription", "", "()Ljava/lang/Integer;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface LOBWebViewConfigurator {

    /* compiled from: LOBWebViewConfigurator.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static Integer overrideToolbarBackNavContentDescription(@NotNull LOBWebViewConfigurator lOBWebViewConfigurator) {
            return null;
        }

        public static boolean toolbarShouldHavBackButton(@NotNull LOBWebViewConfigurator lOBWebViewConfigurator, @NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return false;
        }
    }

    Integer overrideToolbarBackNavContentDescription();

    boolean toolbarShouldHavBackButton(@NotNull Context context);

    void trackAppWebViewBack();

    void trackAppWebViewClose();
}
