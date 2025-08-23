package p367k1;

import android.view.View;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p367k1.C38596b;

/* compiled from: PlatformHapticFeedback.android.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000b\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\f"}, m122960d2 = {"Lk1/c;", "Lk1/a;", "Landroid/view/View;", "view", "<init>", "(Landroid/view/View;)V", "Lk1/b;", "hapticFeedbackType", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)V", "Landroid/view/View;", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: k1.c */
/* loaded from: classes.dex */
public final class C38597c implements InterfaceC38595a {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final View view;

    public C38597c(@NotNull View view) {
        this.view = view;
    }

    @Override // p367k1.InterfaceC38595a
    /* renamed from: a */
    public void mo115458a(int hapticFeedbackType) {
        C38596b.Companion companion = C38596b.INSTANCE;
        if (C38596b.m115460b(hapticFeedbackType, companion.m115461a())) {
            this.view.performHapticFeedback(0);
        } else if (C38596b.m115460b(hapticFeedbackType, companion.m115462b())) {
            this.view.performHapticFeedback(9);
        }
    }
}
