package androidx.compose.p019ui.platform;

import android.view.ActionMode;
import android.view.View;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import p165d1.C21063i;
import p560r1.C63536a;
import p560r1.C63538c;

/* compiled from: AndroidTextToolbar.android.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JW\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0012R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0014R\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R$\u0010 \u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001a8\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, m122960d2 = {"Landroidx/compose/ui/platform/l0;", "Landroidx/compose/ui/platform/s2;", "Landroid/view/View;", "view", "<init>", "(Landroid/view/View;)V", "Ld1/i;", "rect", "Lkotlin/Function0;", "", "onCopyRequested", "onPasteRequested", "onCutRequested", "onSelectAllRequested", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ld1/i;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "b", "()V", "Landroid/view/View;", "Landroid/view/ActionMode;", "Landroid/view/ActionMode;", "actionMode", "Lr1/c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lr1/c;", "textActionModeCallback", "Landroidx/compose/ui/platform/u2;", "<set-?>", "d", "Landroidx/compose/ui/platform/u2;", "getStatus", "()Landroidx/compose/ui/platform/u2;", "status", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.platform.l0 */
/* loaded from: classes.dex */
public final class C3492l0 implements InterfaceC3528s2 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final View view;

    /* renamed from: b, reason: from kotlin metadata */
    public ActionMode actionMode;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C63538c textActionModeCallback = new C63538c(new a(), null, null, null, null, null, 62, null);

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public EnumC3536u2 status = EnumC3536u2.Hidden;

    /* compiled from: AndroidTextToolbar.android.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.platform.l0$a */
    public static final class a extends Lambda implements Function0<Unit> {
        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            C3492l0.this.actionMode = null;
        }
    }

    public C3492l0(@NotNull View view) {
        this.view = view;
    }

    @Override // androidx.compose.p019ui.platform.InterfaceC3528s2
    /* renamed from: a */
    public void mo15124a(@NotNull C21063i rect, Function0<Unit> onCopyRequested, Function0<Unit> onPasteRequested, Function0<Unit> onCutRequested, Function0<Unit> onSelectAllRequested) {
        this.textActionModeCallback.m197887l(rect);
        this.textActionModeCallback.m197883h(onCopyRequested);
        this.textActionModeCallback.m197884i(onCutRequested);
        this.textActionModeCallback.m197885j(onPasteRequested);
        this.textActionModeCallback.m197886k(onSelectAllRequested);
        ActionMode actionMode = this.actionMode;
        if (actionMode == null) {
            this.status = EnumC3536u2.Shown;
            this.actionMode = C3532t2.f19746a.m15223b(this.view, new C63536a(this.textActionModeCallback), 1);
        } else if (actionMode != null) {
            actionMode.invalidate();
        }
    }

    @Override // androidx.compose.p019ui.platform.InterfaceC3528s2
    /* renamed from: b */
    public void mo15125b() {
        this.status = EnumC3536u2.Hidden;
        ActionMode actionMode = this.actionMode;
        if (actionMode != null) {
            actionMode.finish();
        }
        this.actionMode = null;
    }

    @Override // androidx.compose.p019ui.platform.InterfaceC3528s2
    @NotNull
    public EnumC3536u2 getStatus() {
        return this.status;
    }
}
