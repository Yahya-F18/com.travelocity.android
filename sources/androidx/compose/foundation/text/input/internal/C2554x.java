package androidx.compose.foundation.text.input.internal;

import android.os.Build;
import android.view.View;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* compiled from: ComposeInputMethodManager.android.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\"\"\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u0006¨\u0006\b"}, m122960d2 = {"Landroid/view/View;", "view", "Landroidx/compose/foundation/text/input/internal/q;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/view/View;)Landroidx/compose/foundation/text/input/internal/q;", "Lkotlin/Function1;", "Lkotlin/jvm/functions/Function1;", "ComposeInputMethodManagerFactory", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.text.input.internal.x */
/* loaded from: classes.dex */
public final class C2554x {

    /* renamed from: a */
    @NotNull
    public static Function1<? super View, ? extends InterfaceC2491q> f13066a = a.f13067d;

    /* compiled from: ComposeInputMethodManager.android.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroid/view/View;", "view", "Landroidx/compose/foundation/text/input/internal/q;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/view/View;)Landroidx/compose/foundation/text/input/internal/q;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.input.internal.x$a */
    public static final class a extends Lambda implements Function1<View, InterfaceC2491q> {

        /* renamed from: d */
        public static final a f13067d = new a();

        public a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC2491q invoke(@NotNull View view) {
            return Build.VERSION.SDK_INT >= 34 ? new C2550w(view) : new C2538t(view);
        }
    }

    @NotNull
    /* renamed from: a */
    public static final InterfaceC2491q m9779a(@NotNull View view) {
        return f13066a.invoke(view);
    }
}
