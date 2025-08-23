package kotlin;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.view.AbstractC4086d1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import lk1.InterfaceC44157c;
import org.jetbrains.annotations.NotNull;
import tz2.AbstractC74583o;

/* compiled from: ToolbarDuetSurveyViewModel.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J3\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\b¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ljj1/ja;", "Landroidx/lifecycle/d1;", "<init>", "()V", "Ltz2/o;", "experimentProvider", "Llk1/c;", "toolboxSurveySurveySource", "Landroid/content/Context;", "localContext", "Lkotlin/Function0;", "", "onDismiss", "p3", "(Ltz2/o;Llk1/c;Landroid/content/Context;Lkotlin/jvm/functions/Function0;)V", "context", "", "value", "q3", "(Landroid/content/Context;Z)V", "o3", "(Landroid/content/Context;)Z", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jj1.ja */
/* loaded from: classes18.dex */
public final class C36825ja extends AbstractC4086d1 {
    /* renamed from: o3 */
    public final boolean m110313o3(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return context.getSharedPreferences("affiliates_shared_pref", 0).getBoolean("toolbar_duet_survey_pref", false);
    }

    /* renamed from: p3 */
    public final void m110314p3(@NotNull AbstractC74583o experimentProvider, @NotNull InterfaceC44157c toolboxSurveySurveySource, @NotNull Context localContext, @NotNull Function0<Unit> onDismiss) {
        Intrinsics.checkNotNullParameter(experimentProvider, "experimentProvider");
        Intrinsics.checkNotNullParameter(toolboxSurveySurveySource, "toolboxSurveySurveySource");
        Intrinsics.checkNotNullParameter(localContext, "localContext");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        if (!C36721b2.m109741g(experimentProvider) || m110313o3(localContext)) {
            onDismiss.invoke();
        } else {
            toolboxSurveySurveySource.showSurvey(localContext, "SV_8BNcLWJGf9JVr9Q", "SI_1NugO6a8hFkh6TQ");
            m110315q3(localContext, true);
        }
    }

    /* renamed from: q3 */
    public final void m110315q3(@NotNull Context context, boolean value) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("affiliates_shared_pref", 0).edit();
        editorEdit.putBoolean("toolbar_duet_survey_pref", value);
        editorEdit.apply();
    }
}
