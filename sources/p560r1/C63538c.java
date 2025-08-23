package p560r1;

import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21063i;

/* compiled from: TextActionModeCallback.android.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0017\b\u0000\u0018\u00002\u00020\u0001Bk\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u0012\u001a\u00020\u00112\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0014\u001a\u00020\u00112\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0014\u0010\u0013J!\u0010\u0017\u001a\u00020\u00112\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u001dH\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ/\u0010!\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u001d2\u000e\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0002¢\u0006\u0004\b!\u0010\"R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010#\u001a\u0004\b$\u0010%R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R*\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010#\u001a\u0004\b+\u0010%\"\u0004\b,\u0010-R*\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010#\u001a\u0004\b.\u0010%\"\u0004\b/\u0010-R*\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010#\u001a\u0004\b0\u0010%\"\u0004\b1\u0010-R*\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010#\u001a\u0004\b2\u0010%\"\u0004\b3\u0010-¨\u00064"}, m122960d2 = {"Lr1/c;", "", "Lkotlin/Function0;", "", "onActionModeDestroy", "Ld1/i;", "rect", "onCopyRequested", "onPasteRequested", "onCutRequested", "onSelectAllRequested", "<init>", "(Lkotlin/jvm/functions/Function0;Ld1/i;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "Landroid/view/ActionMode;", "mode", "Landroid/view/Menu;", "menu", "", "e", "(Landroid/view/ActionMode;Landroid/view/Menu;)Z", "g", "Landroid/view/MenuItem;", "item", "d", "(Landroid/view/ActionMode;Landroid/view/MenuItem;)Z", PhoneLaunchActivity.TAG, "()V", "m", "(Landroid/view/Menu;)V", "Lr1/b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/view/Menu;Lr1/b;)V", "callback", "b", "(Landroid/view/Menu;Lr1/b;Lkotlin/jvm/functions/Function0;)V", "Lkotlin/jvm/functions/Function0;", "getOnActionModeDestroy", "()Lkotlin/jvm/functions/Function0;", "Ld1/i;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ld1/i;", "l", "(Ld1/i;)V", "getOnCopyRequested", "h", "(Lkotlin/jvm/functions/Function0;)V", "getOnPasteRequested", "j", "getOnCutRequested", "i", "getOnSelectAllRequested", "k", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: r1.c */
/* loaded from: classes.dex */
public final class C63538c {

    /* renamed from: a, reason: from kotlin metadata */
    public final Function0<Unit> onActionModeDestroy;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public C21063i rect;

    /* renamed from: c, reason: from kotlin metadata */
    public Function0<Unit> onCopyRequested;

    /* renamed from: d, reason: from kotlin metadata */
    public Function0<Unit> onPasteRequested;

    /* renamed from: e, reason: from kotlin metadata */
    public Function0<Unit> onCutRequested;

    /* renamed from: f, reason: from kotlin metadata */
    public Function0<Unit> onSelectAllRequested;

    public C63538c(Function0<Unit> function0, @NotNull C21063i c21063i, Function0<Unit> function02, Function0<Unit> function03, Function0<Unit> function04, Function0<Unit> function05) {
        this.onActionModeDestroy = function0;
        this.rect = c21063i;
        this.onCopyRequested = function02;
        this.onPasteRequested = function03;
        this.onCutRequested = function04;
        this.onSelectAllRequested = function05;
    }

    /* renamed from: a */
    public final void m197876a(@NotNull Menu menu, @NotNull EnumC63537b item) {
        menu.add(0, item.getId(), item.getOrder(), item.m197875l()).setShowAsAction(1);
    }

    /* renamed from: b */
    public final void m197877b(Menu menu, EnumC63537b item, Function0<Unit> callback) {
        if (callback != null && menu.findItem(item.getId()) == null) {
            m197876a(menu, item);
        } else {
            if (callback != null || menu.findItem(item.getId()) == null) {
                return;
            }
            menu.removeItem(item.getId());
        }
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final C21063i getRect() {
        return this.rect;
    }

    /* renamed from: d */
    public final boolean m197879d(ActionMode mode, MenuItem item) {
        Intrinsics.m123812g(item);
        int itemId = item.getItemId();
        if (itemId == EnumC63537b.Copy.getId()) {
            Function0<Unit> function0 = this.onCopyRequested;
            if (function0 != null) {
                function0.invoke();
            }
        } else if (itemId == EnumC63537b.Paste.getId()) {
            Function0<Unit> function02 = this.onPasteRequested;
            if (function02 != null) {
                function02.invoke();
            }
        } else if (itemId == EnumC63537b.Cut.getId()) {
            Function0<Unit> function03 = this.onCutRequested;
            if (function03 != null) {
                function03.invoke();
            }
        } else {
            if (itemId != EnumC63537b.SelectAll.getId()) {
                return false;
            }
            Function0<Unit> function04 = this.onSelectAllRequested;
            if (function04 != null) {
                function04.invoke();
            }
        }
        if (mode == null) {
            return true;
        }
        mode.finish();
        return true;
    }

    /* renamed from: e */
    public final boolean m197880e(ActionMode mode, Menu menu) {
        if (menu == null) {
            throw new IllegalArgumentException("onCreateActionMode requires a non-null menu");
        }
        if (mode == null) {
            throw new IllegalArgumentException("onCreateActionMode requires a non-null mode");
        }
        if (this.onCopyRequested != null) {
            m197876a(menu, EnumC63537b.Copy);
        }
        if (this.onPasteRequested != null) {
            m197876a(menu, EnumC63537b.Paste);
        }
        if (this.onCutRequested != null) {
            m197876a(menu, EnumC63537b.Cut);
        }
        if (this.onSelectAllRequested == null) {
            return true;
        }
        m197876a(menu, EnumC63537b.SelectAll);
        return true;
    }

    /* renamed from: f */
    public final void m197881f() {
        Function0<Unit> function0 = this.onActionModeDestroy;
        if (function0 != null) {
            function0.invoke();
        }
    }

    /* renamed from: g */
    public final boolean m197882g(ActionMode mode, Menu menu) {
        if (mode == null || menu == null) {
            return false;
        }
        m197888m(menu);
        return true;
    }

    /* renamed from: h */
    public final void m197883h(Function0<Unit> function0) {
        this.onCopyRequested = function0;
    }

    /* renamed from: i */
    public final void m197884i(Function0<Unit> function0) {
        this.onCutRequested = function0;
    }

    /* renamed from: j */
    public final void m197885j(Function0<Unit> function0) {
        this.onPasteRequested = function0;
    }

    /* renamed from: k */
    public final void m197886k(Function0<Unit> function0) {
        this.onSelectAllRequested = function0;
    }

    /* renamed from: l */
    public final void m197887l(@NotNull C21063i c21063i) {
        this.rect = c21063i;
    }

    /* renamed from: m */
    public final void m197888m(@NotNull Menu menu) {
        m197877b(menu, EnumC63537b.Copy, this.onCopyRequested);
        m197877b(menu, EnumC63537b.Paste, this.onPasteRequested);
        m197877b(menu, EnumC63537b.Cut, this.onCutRequested);
        m197877b(menu, EnumC63537b.SelectAll, this.onSelectAllRequested);
    }

    public /* synthetic */ C63538c(Function0 function0, C21063i c21063i, Function0 function02, Function0 function03, Function0 function04, Function0 function05, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : function0, (i14 & 2) != 0 ? C21063i.INSTANCE.m61942a() : c21063i, (i14 & 4) != 0 ? null : function02, (i14 & 8) != 0 ? null : function03, (i14 & 16) != 0 ? null : function04, (i14 & 32) != 0 ? null : function05);
    }
}
