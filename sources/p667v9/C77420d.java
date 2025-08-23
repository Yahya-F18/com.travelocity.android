package p667v9;

import androidx.view.AbstractC1524s;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BackButtonHandler.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR(\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\t8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0010"}, m122960d2 = {"Lv9/d;", "Landroidx/activity/s;", "", "enabled", "<init>", "(Z)V", "", "handleOnBackPressed", "()V", "Lkotlin/Function0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkotlin/jvm/functions/Function0;", "()Lkotlin/jvm/functions/Function0;", "b", "(Lkotlin/jvm/functions/Function0;)V", "onBackPressed", "showkase_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: v9.d */
/* loaded from: classes12.dex */
public final class C77420d extends AbstractC1524s {

    /* renamed from: a, reason: from kotlin metadata */
    public Function0<Unit> onBackPressed;

    public C77420d(boolean z14) {
        super(z14);
    }

    @NotNull
    /* renamed from: a */
    public final Function0<Unit> m242876a() {
        Function0<Unit> function0 = this.onBackPressed;
        if (function0 != null) {
            return function0;
        }
        Intrinsics.m123828w("onBackPressed");
        return null;
    }

    /* renamed from: b */
    public final void m242877b(@NotNull Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.onBackPressed = function0;
    }

    @Override // androidx.view.AbstractC1524s
    public void handleOnBackPressed() {
        m242876a().invoke();
    }
}
