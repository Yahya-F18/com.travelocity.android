package androidx.compose.foundation.text;

import android.view.KeyEvent;
import androidx.compose.p019ui.input.key.C3252b;
import androidx.compose.p019ui.input.key.C3253c;
import androidx.compose.p019ui.input.key.C3255e;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.PropertyReference1Impl;
import org.jetbrains.annotations.NotNull;

/* compiled from: KeyMapping.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a#\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\"\u001a\u0010\n\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lkotlin/Function1;", "Landroidx/compose/ui/input/key/c;", "", "shortcutModifier", "Landroidx/compose/foundation/text/q;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/jvm/functions/Function1;)Landroidx/compose/foundation/text/q;", "Landroidx/compose/foundation/text/q;", "b", "()Landroidx/compose/foundation/text/q;", "defaultKeyMapping", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.text.r */
/* loaded from: classes.dex */
public final class C2586r {

    /* renamed from: a */
    @NotNull
    public static final InterfaceC2584q f13223a = new c(m9903a(new PropertyReference1Impl() { // from class: androidx.compose.foundation.text.r.b
        @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
        public Object get(Object obj) {
            return Boolean.valueOf(C3255e.m13827e(((C3253c) obj).getNativeKeyEvent()));
        }
    }));

    /* compiled from: KeyMapping.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0007"}, m122960d2 = {"androidx/compose/foundation/text/r$a", "Landroidx/compose/foundation/text/q;", "Landroidx/compose/ui/input/key/c;", "event", "Landroidx/compose/foundation/text/o;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/view/KeyEvent;)Landroidx/compose/foundation/text/o;", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.text.r$a */
    public static final class a implements InterfaceC2584q {

        /* renamed from: a */
        public final /* synthetic */ Function1<C3253c, Boolean> f13224a;

        /* JADX WARN: Multi-variable type inference failed */
        public a(Function1<? super C3253c, Boolean> function1) {
            this.f13224a = function1;
        }

        @Override // androidx.compose.foundation.text.InterfaceC2584q
        /* renamed from: a */
        public EnumC2580o mo9901a(@NotNull KeyEvent event) {
            if (this.f13224a.invoke(C3253c.m13809a(event)).booleanValue() && C3255e.m13828f(event)) {
                if (C3252b.m13793p(C3255e.m13823a(event), C2365a0.f12040a.m8877x())) {
                    return EnumC2580o.REDO;
                }
                return null;
            }
            if (this.f13224a.invoke(C3253c.m13809a(event)).booleanValue()) {
                long jM13823a = C3255e.m13823a(event);
                C2365a0 c2365a0 = C2365a0.f12040a;
                if (C3252b.m13793p(jM13823a, c2365a0.m8857d()) ? true : C3252b.m13793p(jM13823a, c2365a0.m8867n())) {
                    return EnumC2580o.COPY;
                }
                if (C3252b.m13793p(jM13823a, c2365a0.m8874u())) {
                    return EnumC2580o.PASTE;
                }
                if (C3252b.m13793p(jM13823a, c2365a0.m8875v())) {
                    return EnumC2580o.CUT;
                }
                if (C3252b.m13793p(jM13823a, c2365a0.m8854a())) {
                    return EnumC2580o.SELECT_ALL;
                }
                if (C3252b.m13793p(jM13823a, c2365a0.m8876w())) {
                    return EnumC2580o.REDO;
                }
                if (C3252b.m13793p(jM13823a, c2365a0.m8877x())) {
                    return EnumC2580o.UNDO;
                }
                return null;
            }
            if (C3255e.m13827e(event)) {
                return null;
            }
            if (C3255e.m13828f(event)) {
                long jM13823a2 = C3255e.m13823a(event);
                C2365a0 c2365a02 = C2365a0.f12040a;
                if (C3252b.m13793p(jM13823a2, c2365a02.m8862i())) {
                    return EnumC2580o.SELECT_LEFT_CHAR;
                }
                if (C3252b.m13793p(jM13823a2, c2365a02.m8863j())) {
                    return EnumC2580o.SELECT_RIGHT_CHAR;
                }
                if (C3252b.m13793p(jM13823a2, c2365a02.m8864k())) {
                    return EnumC2580o.SELECT_UP;
                }
                if (C3252b.m13793p(jM13823a2, c2365a02.m8861h())) {
                    return EnumC2580o.SELECT_DOWN;
                }
                if (C3252b.m13793p(jM13823a2, c2365a02.m8871r())) {
                    return EnumC2580o.SELECT_PAGE_UP;
                }
                if (C3252b.m13793p(jM13823a2, c2365a02.m8870q())) {
                    return EnumC2580o.SELECT_PAGE_DOWN;
                }
                if (C3252b.m13793p(jM13823a2, c2365a02.m8869p())) {
                    return EnumC2580o.SELECT_LINE_START;
                }
                if (C3252b.m13793p(jM13823a2, c2365a02.m8868o())) {
                    return EnumC2580o.SELECT_LINE_END;
                }
                if (C3252b.m13793p(jM13823a2, c2365a02.m8867n())) {
                    return EnumC2580o.PASTE;
                }
                return null;
            }
            long jM13823a3 = C3255e.m13823a(event);
            C2365a0 c2365a03 = C2365a0.f12040a;
            if (C3252b.m13793p(jM13823a3, c2365a03.m8862i())) {
                return EnumC2580o.LEFT_CHAR;
            }
            if (C3252b.m13793p(jM13823a3, c2365a03.m8863j())) {
                return EnumC2580o.RIGHT_CHAR;
            }
            if (C3252b.m13793p(jM13823a3, c2365a03.m8864k())) {
                return EnumC2580o.UP;
            }
            if (C3252b.m13793p(jM13823a3, c2365a03.m8861h())) {
                return EnumC2580o.DOWN;
            }
            if (C3252b.m13793p(jM13823a3, c2365a03.m8871r())) {
                return EnumC2580o.PAGE_UP;
            }
            if (C3252b.m13793p(jM13823a3, c2365a03.m8870q())) {
                return EnumC2580o.PAGE_DOWN;
            }
            if (C3252b.m13793p(jM13823a3, c2365a03.m8869p())) {
                return EnumC2580o.LINE_START;
            }
            if (C3252b.m13793p(jM13823a3, c2365a03.m8868o())) {
                return EnumC2580o.LINE_END;
            }
            if (C3252b.m13793p(jM13823a3, c2365a03.m8865l())) {
                return EnumC2580o.NEW_LINE;
            }
            if (C3252b.m13793p(jM13823a3, c2365a03.m8856c())) {
                return EnumC2580o.DELETE_PREV_CHAR;
            }
            if (C3252b.m13793p(jM13823a3, c2365a03.m8860g())) {
                return EnumC2580o.DELETE_NEXT_CHAR;
            }
            if (C3252b.m13793p(jM13823a3, c2365a03.m8872s())) {
                return EnumC2580o.PASTE;
            }
            if (C3252b.m13793p(jM13823a3, c2365a03.m8859f())) {
                return EnumC2580o.CUT;
            }
            if (C3252b.m13793p(jM13823a3, c2365a03.m8858e())) {
                return EnumC2580o.COPY;
            }
            if (C3252b.m13793p(jM13823a3, c2365a03.m8873t())) {
                return EnumC2580o.TAB;
            }
            return null;
        }
    }

    /* compiled from: KeyMapping.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0007"}, m122960d2 = {"androidx/compose/foundation/text/r$c", "Landroidx/compose/foundation/text/q;", "Landroidx/compose/ui/input/key/c;", "event", "Landroidx/compose/foundation/text/o;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/view/KeyEvent;)Landroidx/compose/foundation/text/o;", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.text.r$c */
    public static final class c implements InterfaceC2584q {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC2584q f13226a;

        public c(InterfaceC2584q interfaceC2584q) {
            this.f13226a = interfaceC2584q;
        }

        @Override // androidx.compose.foundation.text.InterfaceC2584q
        /* renamed from: a */
        public EnumC2580o mo9901a(@NotNull KeyEvent event) {
            EnumC2580o enumC2580o = null;
            if (C3255e.m13828f(event) && C3255e.m13827e(event)) {
                long jM13823a = C3255e.m13823a(event);
                C2365a0 c2365a0 = C2365a0.f12040a;
                if (C3252b.m13793p(jM13823a, c2365a0.m8862i())) {
                    enumC2580o = EnumC2580o.SELECT_LEFT_WORD;
                } else if (C3252b.m13793p(jM13823a, c2365a0.m8863j())) {
                    enumC2580o = EnumC2580o.SELECT_RIGHT_WORD;
                } else if (C3252b.m13793p(jM13823a, c2365a0.m8864k())) {
                    enumC2580o = EnumC2580o.SELECT_PREV_PARAGRAPH;
                } else if (C3252b.m13793p(jM13823a, c2365a0.m8861h())) {
                    enumC2580o = EnumC2580o.SELECT_NEXT_PARAGRAPH;
                }
            } else if (C3255e.m13827e(event)) {
                long jM13823a2 = C3255e.m13823a(event);
                C2365a0 c2365a02 = C2365a0.f12040a;
                if (C3252b.m13793p(jM13823a2, c2365a02.m8862i())) {
                    enumC2580o = EnumC2580o.LEFT_WORD;
                } else if (C3252b.m13793p(jM13823a2, c2365a02.m8863j())) {
                    enumC2580o = EnumC2580o.RIGHT_WORD;
                } else if (C3252b.m13793p(jM13823a2, c2365a02.m8864k())) {
                    enumC2580o = EnumC2580o.PREV_PARAGRAPH;
                } else if (C3252b.m13793p(jM13823a2, c2365a02.m8861h())) {
                    enumC2580o = EnumC2580o.NEXT_PARAGRAPH;
                } else if (C3252b.m13793p(jM13823a2, c2365a02.m8866m())) {
                    enumC2580o = EnumC2580o.DELETE_PREV_CHAR;
                } else if (C3252b.m13793p(jM13823a2, c2365a02.m8860g())) {
                    enumC2580o = EnumC2580o.DELETE_NEXT_WORD;
                } else if (C3252b.m13793p(jM13823a2, c2365a02.m8856c())) {
                    enumC2580o = EnumC2580o.DELETE_PREV_WORD;
                } else if (C3252b.m13793p(jM13823a2, c2365a02.m8855b())) {
                    enumC2580o = EnumC2580o.DESELECT;
                }
            } else if (C3255e.m13828f(event)) {
                long jM13823a3 = C3255e.m13823a(event);
                C2365a0 c2365a03 = C2365a0.f12040a;
                if (C3252b.m13793p(jM13823a3, c2365a03.m8869p())) {
                    enumC2580o = EnumC2580o.SELECT_LINE_LEFT;
                } else if (C3252b.m13793p(jM13823a3, c2365a03.m8868o())) {
                    enumC2580o = EnumC2580o.SELECT_LINE_RIGHT;
                }
            } else if (C3255e.m13826d(event)) {
                long jM13823a4 = C3255e.m13823a(event);
                C2365a0 c2365a04 = C2365a0.f12040a;
                if (C3252b.m13793p(jM13823a4, c2365a04.m8856c())) {
                    enumC2580o = EnumC2580o.DELETE_FROM_LINE_START;
                } else if (C3252b.m13793p(jM13823a4, c2365a04.m8860g())) {
                    enumC2580o = EnumC2580o.DELETE_TO_LINE_END;
                }
            }
            return enumC2580o == null ? this.f13226a.mo9901a(event) : enumC2580o;
        }
    }

    @NotNull
    /* renamed from: a */
    public static final InterfaceC2584q m9903a(@NotNull Function1<? super C3253c, Boolean> function1) {
        return new a(function1);
    }

    @NotNull
    /* renamed from: b */
    public static final InterfaceC2584q m9904b() {
        return f13223a;
    }
}
