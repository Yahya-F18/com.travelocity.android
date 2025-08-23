package androidx.compose.p019ui.focus;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p500p0.C59138b;

/* compiled from: FocusRequester.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\f\u001a\u00020\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\tH\u0000¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\bR \u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0017"}, m122960d2 = {"Landroidx/compose/ui/focus/y;", "", "<init>", "()V", "", "g", "", "d", "()Z", "Lkotlin/Function1;", "Landroidx/compose/ui/focus/FocusTargetNode;", "onFound", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lkotlin/jvm/functions/Function1;)Z", "e", "Lp0/b;", "Landroidx/compose/ui/focus/a0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lp0/b;", PhoneLaunchActivity.TAG, "()Lp0/b;", "focusRequesterNodes", "b", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.ui.focus.y */
/* loaded from: classes.dex */
public final class C3143y {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: c */
    @NotNull
    public static final C3143y f18032c = new C3143y();

    /* renamed from: d */
    @NotNull
    public static final C3143y f18033d = new C3143y();

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C59138b<InterfaceC3104a0> focusRequesterNodes = new C59138b<>(new InterfaceC3104a0[16], 0);

    /* compiled from: FocusRequester.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR \u0010\f\u001a\u00020\u00078GX\u0087\u0004¢\u0006\u0012\n\u0004\b\f\u0010\t\u0012\u0004\b\u000e\u0010\u0003\u001a\u0004\b\r\u0010\u000b¨\u0006\u000f"}, m122960d2 = {"Landroidx/compose/ui/focus/y$a;", "", "<init>", "()V", "Landroidx/compose/ui/focus/y$a$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Landroidx/compose/ui/focus/y$a$a;", "Landroidx/compose/ui/focus/y;", "Default", "Landroidx/compose/ui/focus/y;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Landroidx/compose/ui/focus/y;", "Cancel", "b", "getCancel$annotations", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.focus.y$a, reason: from kotlin metadata */
    public static final class Companion {

        /* compiled from: FocusRequester.kt */
        @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, m122960d2 = {"Landroidx/compose/ui/focus/y$a$a;", "", "<init>", "()V", "Landroidx/compose/ui/focus/y;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Landroidx/compose/ui/focus/y;", "b", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.compose.ui.focus.y$a$a, reason: collision with other inner class name */
        public static final class C89222a {

            /* renamed from: a */
            @NotNull
            public static final C89222a f18035a = new C89222a();

            @NotNull
            /* renamed from: a */
            public final C3143y m13099a() {
                return new C3143y();
            }

            @NotNull
            /* renamed from: b */
            public final C3143y m13100b() {
                return new C3143y();
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C89222a m13096a() {
            return C89222a.f18035a;
        }

        @NotNull
        /* renamed from: b */
        public final C3143y m13097b() {
            return C3143y.f18033d;
        }

        @NotNull
        /* renamed from: c */
        public final C3143y m13098c() {
            return C3143y.f18032c;
        }

        public Companion() {
        }
    }

    /* compiled from: FocusRequester.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/ui/focus/FocusTargetNode;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/focus/FocusTargetNode;)Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.focus.y$b */
    public static final class b extends Lambda implements Function1<FocusTargetNode, Boolean> {

        /* renamed from: d */
        public static final b f18036d = new b();

        public b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(@NotNull FocusTargetNode focusTargetNode) {
            return Boolean.valueOf(C3126l0.m13018k(focusTargetNode));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:83:0x0059, code lost:
    
        continue;
     */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean m13091c(@org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super androidx.compose.p019ui.focus.FocusTargetNode, java.lang.Boolean> r15) {
        /*
            Method dump skipped, instructions count: 287
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.p019ui.focus.C3143y.m13091c(kotlin.jvm.functions.Function1):boolean");
    }

    /* renamed from: d */
    public final boolean m13092d() {
        return m13091c(b.f18036d);
    }

    /* renamed from: e */
    public final boolean m13093e() {
        if (!this.focusRequesterNodes.m185082t()) {
            throw new IllegalStateException("\n   FocusRequester is not initialized. Here are some possible fixes:\n\n   1. Remember the FocusRequester: val focusRequester = remember { FocusRequester() }\n   2. Did you forget to add a Modifier.focusRequester() ?\n   3. Are you attempting to request focus during composition? Focus requests should be made in\n   response to some event. Eg Modifier.clickable { focusRequester.requestFocus() }\n");
        }
        C59138b<InterfaceC3104a0> c59138b = this.focusRequesterNodes;
        int iM185079q = c59138b.getSize();
        if (iM185079q > 0) {
            InterfaceC3104a0[] interfaceC3104a0ArrM185078p = c59138b.m185078p();
            int i14 = 0;
            while (!C3106b0.m12930a(interfaceC3104a0ArrM185078p[i14])) {
                i14++;
                if (i14 >= iM185079q) {
                }
            }
            return true;
        }
        return false;
    }

    @NotNull
    /* renamed from: f */
    public final C59138b<InterfaceC3104a0> m13094f() {
        return this.focusRequesterNodes;
    }

    /* renamed from: g */
    public final void m13095g() {
        m13092d();
    }
}
