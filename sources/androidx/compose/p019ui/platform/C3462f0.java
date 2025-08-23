package androidx.compose.p019ui.platform;

import android.view.View;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: AndroidComposeView.android.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\t\u0010\b¨\u0006\n"}, m122960d2 = {"Landroidx/compose/ui/platform/f0;", "", "<init>", "()V", "Landroid/view/View;", "view", "", "b", "(Landroid/view/View;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.platform.f0 */
/* loaded from: classes.dex */
public final class C3462f0 {

    /* renamed from: a */
    @NotNull
    public static final C3462f0 f19532a = new C3462f0();

    /* renamed from: a */
    public final void m15001a(@NotNull View view) {
        view.clearViewTranslationCallback();
    }

    /* renamed from: b */
    public final void m15002b(@NotNull View view) {
        view.setViewTranslationCallback(C3447c0.m14919a(ViewTranslationCallbackC3442b0.f19457a));
    }
}
