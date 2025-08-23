package androidx.compose.foundation.text.input.internal;

import android.view.View;
import android.view.inputmethod.EditorInfo;
import androidx.emoji2.text.C3948c;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.jetbrains.annotations.NotNull;

/* compiled from: LegacyPlatformTextInputServiceAdapter.android.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0013\u0010\u0005\u001a\u00020\u0004*\u00020\u0003H\u0002¢\u0006\u0004\b\u0005\u0010\u0006\"4\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00078\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\b\n\u0010\u000b\u0012\u0004\b\u0010\u0010\u0011\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0013"}, m122960d2 = {"Landroidx/compose/foundation/text/input/internal/o2;", "b", "()Landroidx/compose/foundation/text/input/internal/o2;", "Landroid/view/inputmethod/EditorInfo;", "", "d", "(Landroid/view/inputmethod/EditorInfo;)V", "Lkotlin/Function1;", "Landroid/view/View;", "Landroidx/compose/foundation/text/input/internal/i2;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkotlin/jvm/functions/Function1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lkotlin/jvm/functions/Function1;", "setInputMethodManagerFactory", "(Lkotlin/jvm/functions/Function1;)V", "getInputMethodManagerFactory$annotations", "()V", "inputMethodManagerFactory", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.text.input.internal.p2 */
/* loaded from: classes.dex */
public final class C2490p2 {

    /* renamed from: a */
    @NotNull
    public static Function1<? super View, ? extends InterfaceC2455i2> f12824a = a.f12825d;

    /* compiled from: LegacyPlatformTextInputServiceAdapter.android.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.text.input.internal.p2$a */
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<View, C2460j2> {

        /* renamed from: d */
        public static final a f12825d = new a();

        public a() {
            super(1, C2460j2.class, "<init>", "<init>(Landroid/view/View;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: r, reason: merged with bridge method [inline-methods] */
        public final C2460j2 invoke(@NotNull View view) {
            return new C2460j2(view);
        }
    }

    @NotNull
    /* renamed from: b */
    public static final AbstractC2485o2 m9580b() {
        return new C2412a();
    }

    @NotNull
    /* renamed from: c */
    public static final Function1<View, InterfaceC2455i2> m9581c() {
        return f12824a;
    }

    /* renamed from: d */
    public static final void m9582d(EditorInfo editorInfo) {
        if (C3948c.m17958k()) {
            C3948c.m17954c().m17975x(editorInfo);
        }
    }
}
