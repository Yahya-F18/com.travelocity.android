package androidx.compose.p019ui.focus;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.transport.Defaults;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* compiled from: FocusProperties.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\bf\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u00020\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0003\u0010\u0004\"\u0004\b\u0005\u0010\u0006R$\u0010\u000e\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR$\u0010\u0011\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u000f\u0010\u000b\"\u0004\b\u0010\u0010\rR$\u0010\u0014\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0012\u0010\u000b\"\u0004\b\u0013\u0010\rR$\u0010\u0017\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0015\u0010\u000b\"\u0004\b\u0016\u0010\rR$\u0010\u001a\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0018\u0010\u000b\"\u0004\b\u0019\u0010\rR$\u0010\u001d\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u001b\u0010\u000b\"\u0004\b\u001c\u0010\rR$\u0010 \u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u001e\u0010\u000b\"\u0004\b\u001f\u0010\rR$\u0010#\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b!\u0010\u000b\"\u0004\b\"\u0010\rRB\u0010,\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\b0$2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\b0$8W@WX\u0097\u000e¢\u0006\u0012\u0012\u0004\b*\u0010+\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)RB\u00100\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\b0$2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\b0$8W@WX\u0097\u000e¢\u0006\u0012\u0012\u0004\b/\u0010+\u001a\u0004\b-\u0010'\"\u0004\b.\u0010)ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u00061À\u0006\u0001"}, m122960d2 = {"Landroidx/compose/ui/focus/r;", "", "", "w", "()Z", "r", "(Z)V", "canFocus", "Landroidx/compose/ui/focus/y;", "<anonymous parameter 0>", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Landroidx/compose/ui/focus/y;", "y", "(Landroidx/compose/ui/focus/y;)V", "next", "s", "t", "previous", "o", "setUp", "up", "q", "setDown", "down", "n", "setLeft", "left", "b", "setRight", "right", "getStart", "setStart", "start", "getEnd", "setEnd", "end", "Lkotlin/Function1;", "Landroidx/compose/ui/focus/e;", Defaults.ABLY_VERSION_PARAM, "()Lkotlin/jvm/functions/Function1;", "x", "(Lkotlin/jvm/functions/Function1;)V", "getEnter$annotations", "()V", "enter", "p", "u", "getExit$annotations", "exit", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.focus.r */
/* loaded from: classes.dex */
public interface InterfaceC3136r {

    /* compiled from: FocusProperties.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/ui/focus/e;", "it", "Landroidx/compose/ui/focus/y;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)Landroidx/compose/ui/focus/y;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.focus.r$a */
    public static final class a extends Lambda implements Function1<C3111e, C3143y> {

        /* renamed from: d */
        public static final a f18014d = new a();

        public a() {
            super(1);
        }

        @NotNull
        /* renamed from: a */
        public final C3143y m13081a(int i14) {
            return C3143y.INSTANCE.m13098c();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ C3143y invoke(C3111e c3111e) {
            return m13081a(c3111e.getValue());
        }
    }

    /* compiled from: FocusProperties.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/ui/focus/e;", "it", "Landroidx/compose/ui/focus/y;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)Landroidx/compose/ui/focus/y;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.focus.r$b */
    public static final class b extends Lambda implements Function1<C3111e, C3143y> {

        /* renamed from: d */
        public static final b f18015d = new b();

        public b() {
            super(1);
        }

        @NotNull
        /* renamed from: a */
        public final C3143y m13082a(int i14) {
            return C3143y.INSTANCE.m13098c();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ C3143y invoke(C3111e c3111e) {
            return m13082a(c3111e.getValue());
        }
    }

    @NotNull
    /* renamed from: a */
    default C3143y mo13067a() {
        return C3143y.INSTANCE.m13098c();
    }

    @NotNull
    /* renamed from: b */
    default C3143y mo13068b() {
        return C3143y.INSTANCE.m13098c();
    }

    @NotNull
    default C3143y getEnd() {
        return C3143y.INSTANCE.m13098c();
    }

    @NotNull
    default C3143y getStart() {
        return C3143y.INSTANCE.m13098c();
    }

    @NotNull
    /* renamed from: n */
    default C3143y mo13069n() {
        return C3143y.INSTANCE.m13098c();
    }

    @NotNull
    /* renamed from: o */
    default C3143y mo13070o() {
        return C3143y.INSTANCE.m13098c();
    }

    @NotNull
    /* renamed from: p */
    default Function1<C3111e, C3143y> mo13071p() {
        return b.f18015d;
    }

    @NotNull
    /* renamed from: q */
    default C3143y mo13072q() {
        return C3143y.INSTANCE.m13098c();
    }

    /* renamed from: r */
    void mo13073r(boolean z14);

    @NotNull
    /* renamed from: s */
    default C3143y mo13074s() {
        return C3143y.INSTANCE.m13098c();
    }

    @NotNull
    /* renamed from: v */
    default Function1<C3111e, C3143y> mo13077v() {
        return a.f18014d;
    }

    /* renamed from: w */
    boolean mo13078w();

    /* renamed from: t */
    default void mo13075t(@NotNull C3143y c3143y) {
    }

    /* renamed from: u */
    default void mo13076u(@NotNull Function1<? super C3111e, C3143y> function1) {
    }

    /* renamed from: x */
    default void mo13079x(@NotNull Function1<? super C3111e, C3143y> function1) {
    }

    /* renamed from: y */
    default void mo13080y(@NotNull C3143y c3143y) {
    }
}
