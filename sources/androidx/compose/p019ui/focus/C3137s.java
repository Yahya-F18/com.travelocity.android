package androidx.compose.p019ui.focus;

import androidx.compose.p019ui.focus.C3143y;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.transport.Defaults;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* compiled from: FocusProperties.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u000b\u001a\u00020\u00048\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\"\u0010\u0012\u001a\u00020\f8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u0005\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\"\u0010\u0016\u001a\u00020\f8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0014\u0010\u000f\"\u0004\b\u0015\u0010\u0011R\"\u0010\u001a\u001a\u00020\f8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u000e\u001a\u0004\b\u0018\u0010\u000f\"\u0004\b\u0019\u0010\u0011R\"\u0010\u001e\u001a\u00020\f8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u000e\u001a\u0004\b\u001c\u0010\u000f\"\u0004\b\u001d\u0010\u0011R\"\u0010\"\u001a\u00020\f8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u000e\u001a\u0004\b \u0010\u000f\"\u0004\b!\u0010\u0011R\"\u0010%\u001a\u00020\f8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b#\u0010\u000e\u001a\u0004\b\r\u0010\u000f\"\u0004\b$\u0010\u0011R\"\u0010)\u001a\u00020\f8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b&\u0010\u000e\u001a\u0004\b'\u0010\u000f\"\u0004\b(\u0010\u0011R\"\u0010-\u001a\u00020\f8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b*\u0010\u000e\u001a\u0004\b+\u0010\u000f\"\u0004\b,\u0010\u0011R4\u00107\u001a\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020\f0.8\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0004\b0\u00101\u0012\u0004\b6\u0010\u0003\u001a\u0004\b2\u00103\"\u0004\b4\u00105R4\u0010<\u001a\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020\f0.8\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0004\b8\u00101\u0012\u0004\b;\u0010\u0003\u001a\u0004\b9\u00103\"\u0004\b:\u00105¨\u0006="}, m122960d2 = {"Landroidx/compose/ui/focus/s;", "Landroidx/compose/ui/focus/r;", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", "w", "()Z", "r", "(Z)V", "canFocus", "Landroidx/compose/ui/focus/y;", "b", "Landroidx/compose/ui/focus/y;", "()Landroidx/compose/ui/focus/y;", "y", "(Landroidx/compose/ui/focus/y;)V", "next", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "s", "t", "previous", "d", "o", "setUp", "up", "e", "q", "setDown", "down", PhoneLaunchActivity.TAG, "n", "setLeft", "left", "g", "setRight", "right", "h", "getStart", "setStart", "start", "i", "getEnd", "setEnd", "end", "Lkotlin/Function1;", "Landroidx/compose/ui/focus/e;", "j", "Lkotlin/jvm/functions/Function1;", Defaults.ABLY_VERSION_PARAM, "()Lkotlin/jvm/functions/Function1;", "x", "(Lkotlin/jvm/functions/Function1;)V", "getEnter$annotations", "enter", "k", "p", "u", "getExit$annotations", "exit", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.focus.s */
/* loaded from: classes.dex */
public final class C3137s implements InterfaceC3136r {

    /* renamed from: a, reason: from kotlin metadata */
    public boolean canFocus = true;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public C3143y next;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public C3143y previous;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public C3143y up;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public C3143y down;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public C3143y left;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public C3143y right;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public C3143y start;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public C3143y end;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public Function1<? super C3111e, C3143y> enter;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public Function1<? super C3111e, C3143y> exit;

    /* compiled from: FocusProperties.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/ui/focus/e;", "it", "Landroidx/compose/ui/focus/y;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)Landroidx/compose/ui/focus/y;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.focus.s$a */
    public static final class a extends Lambda implements Function1<C3111e, C3143y> {

        /* renamed from: d */
        public static final a f18027d = new a();

        public a() {
            super(1);
        }

        @NotNull
        /* renamed from: a */
        public final C3143y m13083a(int i14) {
            return C3143y.INSTANCE.m13098c();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ C3143y invoke(C3111e c3111e) {
            return m13083a(c3111e.getValue());
        }
    }

    /* compiled from: FocusProperties.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/ui/focus/e;", "it", "Landroidx/compose/ui/focus/y;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)Landroidx/compose/ui/focus/y;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.focus.s$b */
    public static final class b extends Lambda implements Function1<C3111e, C3143y> {

        /* renamed from: d */
        public static final b f18028d = new b();

        public b() {
            super(1);
        }

        @NotNull
        /* renamed from: a */
        public final C3143y m13084a(int i14) {
            return C3143y.INSTANCE.m13098c();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ C3143y invoke(C3111e c3111e) {
            return m13084a(c3111e.getValue());
        }
    }

    public C3137s() {
        C3143y.Companion companion = C3143y.INSTANCE;
        this.next = companion.m13098c();
        this.previous = companion.m13098c();
        this.up = companion.m13098c();
        this.down = companion.m13098c();
        this.left = companion.m13098c();
        this.right = companion.m13098c();
        this.start = companion.m13098c();
        this.end = companion.m13098c();
        this.enter = a.f18027d;
        this.exit = b.f18028d;
    }

    @Override // androidx.compose.p019ui.focus.InterfaceC3136r
    @NotNull
    /* renamed from: a, reason: from getter */
    public C3143y getNext() {
        return this.next;
    }

    @Override // androidx.compose.p019ui.focus.InterfaceC3136r
    @NotNull
    /* renamed from: b, reason: from getter */
    public C3143y getRight() {
        return this.right;
    }

    @Override // androidx.compose.p019ui.focus.InterfaceC3136r
    @NotNull
    public C3143y getEnd() {
        return this.end;
    }

    @Override // androidx.compose.p019ui.focus.InterfaceC3136r
    @NotNull
    public C3143y getStart() {
        return this.start;
    }

    @Override // androidx.compose.p019ui.focus.InterfaceC3136r
    @NotNull
    /* renamed from: n, reason: from getter */
    public C3143y getLeft() {
        return this.left;
    }

    @Override // androidx.compose.p019ui.focus.InterfaceC3136r
    @NotNull
    /* renamed from: o, reason: from getter */
    public C3143y getUp() {
        return this.up;
    }

    @Override // androidx.compose.p019ui.focus.InterfaceC3136r
    @NotNull
    /* renamed from: p */
    public Function1<C3111e, C3143y> mo13071p() {
        return this.exit;
    }

    @Override // androidx.compose.p019ui.focus.InterfaceC3136r
    @NotNull
    /* renamed from: q, reason: from getter */
    public C3143y getDown() {
        return this.down;
    }

    @Override // androidx.compose.p019ui.focus.InterfaceC3136r
    /* renamed from: r */
    public void mo13073r(boolean z14) {
        this.canFocus = z14;
    }

    @Override // androidx.compose.p019ui.focus.InterfaceC3136r
    @NotNull
    /* renamed from: s, reason: from getter */
    public C3143y getPrevious() {
        return this.previous;
    }

    @Override // androidx.compose.p019ui.focus.InterfaceC3136r
    /* renamed from: t */
    public void mo13075t(@NotNull C3143y c3143y) {
        this.previous = c3143y;
    }

    @Override // androidx.compose.p019ui.focus.InterfaceC3136r
    /* renamed from: u */
    public void mo13076u(@NotNull Function1<? super C3111e, C3143y> function1) {
        this.exit = function1;
    }

    @Override // androidx.compose.p019ui.focus.InterfaceC3136r
    @NotNull
    /* renamed from: v */
    public Function1<C3111e, C3143y> mo13077v() {
        return this.enter;
    }

    @Override // androidx.compose.p019ui.focus.InterfaceC3136r
    /* renamed from: w, reason: from getter */
    public boolean getCanFocus() {
        return this.canFocus;
    }

    @Override // androidx.compose.p019ui.focus.InterfaceC3136r
    /* renamed from: x */
    public void mo13079x(@NotNull Function1<? super C3111e, C3143y> function1) {
        this.enter = function1;
    }

    @Override // androidx.compose.p019ui.focus.InterfaceC3136r
    /* renamed from: y */
    public void mo13080y(@NotNull C3143y c3143y) {
        this.next = c3143y;
    }
}
