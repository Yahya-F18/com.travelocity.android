package androidx.compose.foundation.text;

import android.view.KeyEvent;
import androidx.compose.p019ui.input.key.C3252b;
import androidx.compose.p019ui.input.key.C3255e;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: KeyMapping.android.kt */
@Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0005\"\u001a\u0010\u0004\u001a\u00020\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0001\u0010\u0002\u001a\u0004\b\u0001\u0010\u0003¨\u0006\u0005"}, m122960d2 = {"Landroidx/compose/foundation/text/q;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/compose/foundation/text/q;", "()Landroidx/compose/foundation/text/q;", "platformDefaultKeyMapping", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.text.s */
/* loaded from: classes.dex */
public final class C2588s {

    /* renamed from: a */
    @NotNull
    public static final InterfaceC2584q f13256a = new a();

    /* compiled from: KeyMapping.android.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0007"}, m122960d2 = {"androidx/compose/foundation/text/s$a", "Landroidx/compose/foundation/text/q;", "Landroidx/compose/ui/input/key/c;", "event", "Landroidx/compose/foundation/text/o;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/view/KeyEvent;)Landroidx/compose/foundation/text/o;", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.text.s$a */
    public static final class a implements InterfaceC2584q {
        @Override // androidx.compose.foundation.text.InterfaceC2584q
        /* renamed from: a */
        public EnumC2580o mo9901a(@NotNull KeyEvent event) {
            EnumC2580o enumC2580o = null;
            if (C3255e.m13828f(event) && C3255e.m13826d(event)) {
                long jM13823a = C3255e.m13823a(event);
                C2365a0 c2365a0 = C2365a0.f12040a;
                if (C3252b.m13793p(jM13823a, c2365a0.m8862i())) {
                    enumC2580o = EnumC2580o.SELECT_LINE_LEFT;
                } else if (C3252b.m13793p(jM13823a, c2365a0.m8863j())) {
                    enumC2580o = EnumC2580o.SELECT_LINE_RIGHT;
                } else if (C3252b.m13793p(jM13823a, c2365a0.m8864k())) {
                    enumC2580o = EnumC2580o.SELECT_HOME;
                } else if (C3252b.m13793p(jM13823a, c2365a0.m8861h())) {
                    enumC2580o = EnumC2580o.SELECT_END;
                }
            } else if (C3255e.m13826d(event)) {
                long jM13823a2 = C3255e.m13823a(event);
                C2365a0 c2365a02 = C2365a0.f12040a;
                if (C3252b.m13793p(jM13823a2, c2365a02.m8862i())) {
                    enumC2580o = EnumC2580o.LINE_LEFT;
                } else if (C3252b.m13793p(jM13823a2, c2365a02.m8863j())) {
                    enumC2580o = EnumC2580o.LINE_RIGHT;
                } else if (C3252b.m13793p(jM13823a2, c2365a02.m8864k())) {
                    enumC2580o = EnumC2580o.HOME;
                } else if (C3252b.m13793p(jM13823a2, c2365a02.m8861h())) {
                    enumC2580o = EnumC2580o.END;
                }
            }
            return enumC2580o == null ? C2586r.m9904b().mo9901a(event) : enumC2580o;
        }
    }

    @NotNull
    /* renamed from: a */
    public static final InterfaceC2584q m9909a() {
        return f13256a;
    }
}
